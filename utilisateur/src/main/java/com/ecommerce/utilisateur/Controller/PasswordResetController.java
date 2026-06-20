package com.ecommerce.utilisateur.Controller;

import com.ecommerce.utilisateur.Dto.ForgotPasswordRequest;
import com.ecommerce.utilisateur.Dto.ResetPasswordRequest;
import com.ecommerce.utilisateur.Dto.VerifyCodeRequest;
import com.ecommerce.utilisateur.Service.PasswordResetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class PasswordResetController {

    private final PasswordResetService passwordResetService;

    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(
            @RequestBody ForgotPasswordRequest request
    ) {

        passwordResetService.forgotPassword(request);

        return ResponseEntity.ok(
                "Si le compte existe, un code a été envoyé"
        );
    }

    @PostMapping("/verify-reset-code")
    public ResponseEntity<?> verifyCode(
            @RequestBody VerifyCodeRequest request
    ) {

        passwordResetService.verifyCode(request);

        return ResponseEntity.ok("Code valide");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(
            @RequestBody ResetPasswordRequest request
    ) {

        passwordResetService.resetPassword(request);

        return ResponseEntity.ok(
                "Mot de passe réinitialisé"
        );
    }
}