package com.ecommerce.notification.controller;



import com.ecommerce.notification.client.UtilisateurClient;
import com.ecommerce.notification.dto.ResponseUtilisateur;
import com.ecommerce.notification.service.EmailService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/email")
public class EmailController {


    private final EmailService emailService;
    private final UtilisateurClient  utilisateurClient;
    @PostMapping("/confirmation")
    public ResponseEntity<String> sendConfirmation(@RequestBody UUID utilisateurId) {
        try {
            ResponseUtilisateur responseUtilisateur = utilisateurClient.getUser(utilisateurId);
            emailService.sendConfirmation(responseUtilisateur);
            return ResponseEntity.ok("Email envoyé à " + responseUtilisateur.getEmail());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Erreur : " + e.getMessage());
        }
    }
    @PostMapping("/send-reset-code")
    public void sendResetCode(
            @RequestParam String email,
            @RequestParam String code
    ) {

        emailService.sendResetCode(email, code);
    }
}