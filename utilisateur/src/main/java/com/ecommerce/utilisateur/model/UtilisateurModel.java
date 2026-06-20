package com.ecommerce.utilisateur.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@Table(name = "utilisateur")
public class UtilisateurModel {

	  @Id
	    @GeneratedValue
	    private UUID id;

	    private String nom;

	    private String email;
	    private String motDePasse;
	    private String role;
	@JsonIgnore
	@OneToMany(
			mappedBy = "utilisateur",
			cascade = CascadeType.ALL,
			orphanRemoval = true
	)
	private List<PasswordResetCode> resetCodes =
			new ArrayList<>();


	
	}



