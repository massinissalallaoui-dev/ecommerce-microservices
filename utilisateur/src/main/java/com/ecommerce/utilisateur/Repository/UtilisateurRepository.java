package com.ecommerce.utilisateur.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.utilisateur.model.*;

import java.util.Optional;
import java.util.UUID;

public interface UtilisateurRepository extends JpaRepository<UtilisateurModel, UUID> {
    Optional<UtilisateurModel> findByEmail(String email);

}
