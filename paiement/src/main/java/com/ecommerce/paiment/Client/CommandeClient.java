package com.ecommerce.paiment.Client;

import Dto.ResponseCommande;

import com.ecommerce.paiment.Config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name="commande-service" ,configuration = FeignConfig.class,url="http://commande-service:8080" )
public interface CommandeClient {
    @GetMapping("/internal/commandes/{id}")
    ResponseCommande getMontant(@PathVariable Long id);
    @GetMapping("/internal/valider/{id}")
    void validerCommande(@PathVariable Long id);
}





