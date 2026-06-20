package com.ecommerce.notification.client;


import com.ecommerce.notification.dto.ResponseUtilisateur;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;



@FeignClient(name ="notification-service",configuration = com.ecommerce.notification.Config.FeignConfig.class,url ="http://utilisateur-service:8080" )
public interface UtilisateurClient {
    @GetMapping("/internal/user")
    ResponseUtilisateur getUser(
            @RequestParam("utilisateurId")
            UUID utilisateurId
    );}
