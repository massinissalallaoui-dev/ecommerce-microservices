package com.ecommerce.paiment.Security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


@Component
public class JwtUtil {
    @Value("${jwt.secret.key.service}")
    private String SecretKey;

    private static final long EXPIRATION_TIME = 5 * 60 * 1000;


    public String generateServiceToken() {

        Map<String, Object> claims = new HashMap<>();
        claims.put("service", "PAIMENT");
        claims.put("role", "SERVICE_PAIMENT");

        return Jwts.builder()
                .setClaims(claims)
                .setSubject("paiment-service")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS256, SecretKey)
                .compact();
    }



}
