package com.ecommerce.utilisateur.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "notification-service",url = "http://notification-service:8080")
public interface NotificationClient {

    @PostMapping("/api/email/send-reset-code")
    void sendResetCode(
            @RequestParam String email,
            @RequestParam String code
    );
}
