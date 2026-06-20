package com.ecommerce.panier.Controller;

import com.ecommerce.panier.Dto.AjouterArticleRequest;
import com.ecommerce.panier.Dto.utilisateurPrincipal;
import com.ecommerce.panier.Model.PanierModel;
import com.ecommerce.panier.Service.PanierService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class PanierController {

    private final PanierService panierService;

    @GetMapping("/panier/monPanier")
    public ResponseEntity<?> obtenirPanier(Authentication authentication) {
        try {
            utilisateurPrincipal user = (utilisateurPrincipal) authentication.getPrincipal();
            UUID utilisateurId = user.getId();
            PanierModel panier = panierService.obtenirPanier(utilisateurId);
            return ResponseEntity.ok(panier);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @PostMapping("/panier/ajouter")
    public ResponseEntity<?> ajouterArticle(Authentication authentication,
                                            @RequestBody List<AjouterArticleRequest> request) {
        try {
            utilisateurPrincipal user = (utilisateurPrincipal) authentication.getPrincipal();
            UUID utilisateurId = user.getId();
            PanierModel panier = panierService.ajouterArticle(utilisateurId, request);
            return ResponseEntity.ok(panier);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @DeleteMapping("/panier/{utilisateurId}/vider")
    public ResponseEntity<?> viderPanier(@PathVariable UUID utilisateurId) {
        try {
            PanierModel panier = panierService.viderPanier(utilisateurId);
            return ResponseEntity.ok(panier);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @DeleteMapping("/internal/{utilisateurId}/vider")
    public ResponseEntity<?> vider(@PathVariable UUID utilisateurId) {
        try {
            PanierModel panier = panierService.viderPanier(utilisateurId);
            return ResponseEntity.ok(panier);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @GetMapping("/internal/monPanier/{utilisateurId}")
    public ResponseEntity<?> obtenirPanier(@PathVariable UUID utilisateurId) {
        try {
            PanierModel panier = panierService.obtenirPanier(utilisateurId);
            return ResponseEntity.ok(panier);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}