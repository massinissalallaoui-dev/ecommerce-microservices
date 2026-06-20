package com.ecommerce.commande.Client;


import com.ecommerce.commande.config.FeignConfig;
import com.ecommerce.commande.dto.PanierResponseDTO;


import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "service-panier",
configuration = FeignConfig .class,url = "http://panier-service:8080")
public interface PanierClient {
    @GetMapping("/internal/monPanier/{utilisateurId}")
    PanierResponseDTO obtenirPanier(@PathVariable("utilisateurId") UUID utilisateurId);

    @DeleteMapping("/internal" +
            "/{utilisateurId}/vider")
  void SupprimerPanier(@PathVariable ("utilisateurId")UUID utilisateurId);

}