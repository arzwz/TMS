package com.dansmultipro.TMS.service.impl;


import com.dansmultipro.TMS.pojo.AuthorizationPojo;
import com.dansmultipro.TMS.service.PrincipalService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class PrincipalServiceImpl implements PrincipalService {
    @Override
    public AuthorizationPojo getPrincipal() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) {
            throw new UsernameNotFoundException("invalid Login");
        }
        return (AuthorizationPojo) auth.getPrincipal();
    }
}
