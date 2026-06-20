package com.ecommerce.commande.Client;

import com.ecommerce.commande.dto.ProduitResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "service-produit",url = "http://produit-service:8080")
public interface ProduitClient {
    @GetMapping("/api/produit/{reference}")
    ProduitResponse obtenirProduit(@PathVariable("reference") String reference);

 @PutMapping("/api/produit/decrement/{reference}")
    void decerementStock(@PathVariable("reference") String reference, @RequestBody int quantite);



}
