package com.ecommerce.commande.controller;

import java.util.List;
import java.util.Map;

import com.ecommerce.commande.dto.ResponsePaiment;
import com.ecommerce.commande.dto.utilisateurPrincipal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.commande.Model.CommandeModel;
import com.ecommerce.commande.service.CommandeService;

@RestController
public class CommandeController {

    private final CommandeService commandeService;

    public CommandeController(CommandeService commandeService) {
        this.commandeService = commandeService;
    }

    @GetMapping("/api/commandes")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAllCommande() {
        List<CommandeModel> commandes = commandeService.getAllCommande();
        if (commandes.isEmpty()) {
            return ResponseEntity.ok(Map.of("message", "Aucune commande trouvée dans la base de données."));
        }
        return ResponseEntity.ok(commandes);
    }

    @DeleteMapping("/api/commandes/{id}")
    public ResponseEntity<?> deleteCommande(@PathVariable Long id) {
        try {
            commandeService.deleteCommande(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
        }
    }

    @PostMapping("/api/commandes")
    public ResponseEntity<CommandeModel> createCommande(Authentication authentication) {
        utilisateurPrincipal user = (utilisateurPrincipal) authentication.getPrincipal();
        CommandeModel commande = commandeService.creerCommande(user.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(commande);
    }

    @GetMapping("/api/commandes/{id}")
    public ResponseEntity<?> getCommande(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(commandeService.getCommande(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/api/commandes/user")
    public ResponseEntity<?> getAllCommandeOfUtilisateur(Authentication authentication) {
        try {
            utilisateurPrincipal user = (utilisateurPrincipal)  authentication.getPrincipal();
            return ResponseEntity.ok(commandeService.getAllCommandeOfUtilisateur(user.getId()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/internal/commandes/{id}")
    public ResponseEntity<ResponsePaiment> getInfo(@PathVariable Long id) {
        return ResponseEntity.ok(commandeService.getMontant(id));
    }

    @GetMapping("/internal/valider/{id}")
    public ResponseEntity<?> validerCommande(@PathVariable Long id) {
        commandeService.validerCommande(id);
        return ResponseEntity.ok().build();
    }
}