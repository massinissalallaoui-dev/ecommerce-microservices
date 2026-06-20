package com.ecommerce.commande.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class LigneCommande { 
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;

    private String nomDeProduit;

	
	private Integer quantite;

    private Double prix;

    @ManyToOne
    @JoinColumn(name = "commande_id")
    @JsonBackReference
    private CommandeModel commande;






}



