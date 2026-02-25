package com.dansmultipro.TMS.filter;

import com.dansmultipro.TMS.pojo.AuthorizationPojo;
import com.dansmultipro.TMS.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class TokenFilter extends OncePerRequestFilter {
    private final List<RequestMatcher> requestMatchers;

    public TokenFilter(List<RequestMatcher> requestMatchers) {
        this.requestMatchers = requestMatchers;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
        var matched = requestMatchers.stream()
                .anyMatch(m -> m.matches(request));
        if (!matched) {
            try {
                var authHeader = request.getHeader("Authorization");
                if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                    response.setStatus(HttpStatus.UNAUTHORIZED.value());
                    return;
                }
                var token = authHeader.substring(7);
                var claims = JwtUtil.validateToken(token);

                var data = new AuthorizationPojo(claims.get("id").toString());
                var auth = new UsernamePasswordAuthenticationToken(data, null, null);

                SecurityContextHolder.getContext().setAuthentication(auth);
                filterChain.doFilter(request, response);
            } catch (Exception e) {
                e.printStackTrace();
                response.setStatus(HttpStatus.UNAUTHORIZED.value());
            }
        } else {
            filterChain.doFilter(request, response);
        }
    }

}
