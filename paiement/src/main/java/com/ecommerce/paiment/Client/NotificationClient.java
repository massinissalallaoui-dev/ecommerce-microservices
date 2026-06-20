package com.ecommerce.paiment.Client;

import com.ecommerce.paiment.Config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.UUID;

@FeignClient(name ="notification-service",configuration = FeignConfig.class,url ="http://notification-service:8080" )
public interface NotificationClient {
    @PostMapping("/api/email/confirmation")
    void envoyerNotif(@RequestBody UUID idUtilisateur);
}
