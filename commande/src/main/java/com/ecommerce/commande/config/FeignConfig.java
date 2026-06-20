package com.ecommerce.commande.config;

import com.ecommerce.commande.security.JwtUtil;

import feign.RequestInterceptor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.ecommerce.commande.security.JwtUtilService;

@Configuration
public class FeignConfig {

    @Autowired
    private JwtUtilService jwtUtilService;

    @Bean
    public RequestInterceptor requestInterceptor() {
        return requestTemplate -> {
            String token = jwtUtilService.generateServiceToken();
            requestTemplate.header("Authorization", "Bearer " + token);
        };
    }
}
