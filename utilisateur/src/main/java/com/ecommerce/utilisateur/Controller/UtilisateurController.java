package com.ecommerce.utilisateur.Controller;

import com.ecommerce.utilisateur.Dto.*;
import com.ecommerce.utilisateur.Service.UtilisateurService;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController

public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    public UtilisateurController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @GetMapping("/api/users/all")
    public ResponseEntity<?> getAllUtilisateur() {
        List<ResponseUtilisateur> utilisateurs = utilisateurService.getAllUtilisateurs();
        if (utilisateurs.isEmpty()) {
            return ResponseEntity.ok(Map.of("message", "aucun Utilisateur nest trouver"));
        }
        return ResponseEntity.ok(utilisateurs);
    }

    @GetMapping("/api/users/{id}")
    public ResponseEntity<?> getUtilisateurById(@PathVariable UUID id) {
        ResponseUtilisateur utilisateur = utilisateurService.getUtilisateurById(id);
        return ResponseEntity.ok(utilisateur);
    }

    @PostMapping("/api/users/register")
    public ResponseEntity<ResponseUtilisateur> createUtilisateur(@RequestBody CreationUtilisateurRequest request) {
        ResponseUtilisateur utilisateurEnregis = utilisateurService.createUtilisateur(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(utilisateurEnregis);
    }

    @DeleteMapping("/api/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteUtilisateur(@PathVariable UUID id) {
        try {
            utilisateurService.deleteUtilisateur(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/api/users/{id}")
    public ResponseEntity<?> updateUtilisateur(
            @PathVariable UUID id,
            @RequestBody UpdateUtilisateurRequest request) {
        ResponseUtilisateur updated = utilisateurService.updateUtilisateur(id, request);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/api/users/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            String token = utilisateurService.login(request);
            return ResponseEntity.ok(token);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/api/users/me")
    public ResponseEntity<?> getUtilisateurByEmail(Authentication authentication) {
        utilisateurPrincipal user = (utilisateurPrincipal) authentication.getPrincipal();
        return ResponseEntity.ok(utilisateurService.getUtilisateurByEmail(user.getEmail()));
    }

    @PutMapping("/api/users/Motdepasse/{id}")
    public ResponseEntity<?> updateMotDePasse(
            @PathVariable UUID id,
            @RequestBody Passwordupdate req) {
        try {
            utilisateurService.updateMotdePasse(id, req);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/internal/user")
    public ResponseEntity<?> getUtilisateur(@RequestParam UUID utilisateurId) {
        ResponseUtilisateur utilisateur = utilisateurService.getUtilisateurById(utilisateurId);
        return ResponseEntity.ok(utilisateur);
    }
}




