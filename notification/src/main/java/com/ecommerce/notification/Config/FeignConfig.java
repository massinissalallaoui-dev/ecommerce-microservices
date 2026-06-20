package com.ecommerce.notification.Config;



import com.ecommerce.notification.Security.JwtUtilService;
import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Autowired
    private JwtUtilService jwtUtil;

    @Bean
    public RequestInterceptor requestInterceptor() {
        return requestTemplate -> {
            String token = jwtUtil.generateServiceToken();
            requestTemplate.header("Authorization", "Bearer " + token);
        };
    }
}