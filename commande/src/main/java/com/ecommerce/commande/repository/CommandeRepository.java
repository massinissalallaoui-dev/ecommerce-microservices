package com.ecommerce.commande.repository;
import com.ecommerce.commande.Model.*;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandeRepository extends JpaRepository<CommandeModel, Long> {
	  List<CommandeModel> findAllByUtilisateurId(UUID utilisateurId);
}
