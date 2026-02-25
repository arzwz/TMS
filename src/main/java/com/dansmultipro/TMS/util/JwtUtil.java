package com.dansmultipro.TMS.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import java.sql.Timestamp;
import java.util.HashMap;

public class JwtUtil {
    private static final String secretKeyStr = "a361897b4514bc93f460c4e00a185787ba508915772bcb80d9ef3c4becaf115afdab68c99734945ab690d4f4f379103380cc7987ed62338ea7fc16a76338fb0a";

    public static String generateToken(String id, Timestamp timestamp) {
        var claims = new HashMap<String, Object>();
        claims.put("id", id);
        claims.put("exp", timestamp);
        var secretKey =
                Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretKeyStr));
        var jwtBuilder =
                Jwts.builder().signWith(secretKey).setClaims(claims);
        return jwtBuilder.compact();
    }

    public static Claims validateToken(String token) {
        var secretKey =
                Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretKeyStr));
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (ExpiredJwtException e) {
            throw new RuntimeException("EXPIRED_TOKEN");
        } catch (JwtException je) {
            throw new RuntimeException("INVALID_TOKEN");
        }
    }
}
