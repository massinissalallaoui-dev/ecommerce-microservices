package com.ecommerce.panier.Client;



import com.ecommerce.panier.Dto.ProduitResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "service-produit",url = "http://produit-service:8080")
public interface ProduitClient {

    @GetMapping("api/produit/{reference}")
    ProduitResponse obtenirProduit(@PathVariable("reference") String reference);
}
