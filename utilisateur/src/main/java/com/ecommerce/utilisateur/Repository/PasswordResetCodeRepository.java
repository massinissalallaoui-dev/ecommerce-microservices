package com.ecommerce.utilisateur.Repository;

import com.ecommerce.utilisateur.model.PasswordResetCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PasswordResetCodeRepository
        extends JpaRepository<PasswordResetCode, Long> {

    Optional<PasswordResetCode>
    findTopByUtilisateurEmailOrderByIdDesc(String email);

    Optional<PasswordResetCode>
    findByCodeAndUtilisateurEmail(String code, String email);
}
