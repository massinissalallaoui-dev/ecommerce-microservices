package com.ecommerce.utilisateur.Service;

import com.ecommerce.utilisateur.Dto.ForgotPasswordRequest;
import com.ecommerce.utilisateur.Dto.ResetPasswordRequest;
import com.ecommerce.utilisateur.Dto.VerifyCodeRequest;
import com.ecommerce.utilisateur.Repository.PasswordResetCodeRepository;
import com.ecommerce.utilisateur.Repository.UtilisateurRepository;
import com.ecommerce.utilisateur.client.NotificationClient;
import com.ecommerce.utilisateur.model.PasswordResetCode;
import com.ecommerce.utilisateur.model.UtilisateurModel;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class PasswordResetService {

    private final UtilisateurRepository userRepository;
    private final PasswordResetCodeRepository codeRepository;
    private final PasswordEncoder passwordEncoder;
    private final NotificationClient notificationClient;

    private static final int MAX_ATTEMPTS = 5;

    public void forgotPassword(ForgotPasswordRequest request) {

        Optional<UtilisateurModel> optionalUser =
                userRepository.findByEmail(request.getEmail());

        // Toujours répondre pareil
        if (optionalUser.isEmpty()) {
            return;
        }

        UtilisateurModel user = optionalUser.get();

        String code = String.format(
                "%06d",
                new SecureRandom().nextInt(999999)
        );

        PasswordResetCode resetCode =
                PasswordResetCode.builder()
                        .code(code)
                        .utilisateur(user)
                        .used(false)
                        .attempts(0)
                        .expirationDate(
                                LocalDateTime.now().plusMinutes(10)
                        )
                        .build();

        codeRepository.save(resetCode);

        notificationClient.sendResetCode(
                user.getEmail(),
                code
        );
    }

    public boolean verifyCode(VerifyCodeRequest request) {

        PasswordResetCode resetCode =
                codeRepository
                        .findByCodeAndUtilisateurEmail(
                                request.getCode(),
                                request.getEmail()
                        )
                        .orElseThrow(() ->
                                new RuntimeException("Code invalide"));

        validateCode(resetCode);

        return true;
    }

    public void resetPassword(ResetPasswordRequest request) {

        if (!request.getNewPassword()
                .equals(request.getConfirmPassword())) {

            throw new RuntimeException(
                    "Les mots de passe ne correspondent pas");
        }

        PasswordResetCode resetCode =
                codeRepository
                        .findByCodeAndUtilisateurEmail(
                                request.getCode(),
                                request.getEmail()
                        )
                        .orElseThrow(() ->
                                new RuntimeException("Code invalide"));

        validateCode(resetCode);

        UtilisateurModel user = resetCode.getUtilisateur();

        user.setMotDePasse(
                passwordEncoder.encode(
                        request.getNewPassword()
                )
        );

        userRepository.save(user);

        resetCode.setUsed(true);

        codeRepository.save(resetCode);
    }

    private void validateCode(PasswordResetCode resetCode) {

        if (resetCode.isUsed()) {
            throw new RuntimeException(
                    "Code déjà utilisé");
        }

        if (resetCode.getExpirationDate()
                .isBefore(LocalDateTime.now())) {

            throw new RuntimeException(
                    "Code expiré");
        }

        if (resetCode.getAttempts() >= MAX_ATTEMPTS) {

            throw new RuntimeException(
                    "Trop de tentatives");
        }

        resetCode.setAttempts(
                resetCode.getAttempts() + 1
        );

        codeRepository.save(resetCode);
    }
}