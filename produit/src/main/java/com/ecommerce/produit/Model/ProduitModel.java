package com.ecommerce.produit.Model;


import lombok.Data;
import org.hibernate.annotations.ManyToAny;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Data
public class ProduitModel {
	@Id
	@NotBlank(message="il faut fournir la reference svp")
	 
	private String reference;
	@NotBlank(message="il faut fournir le nom DE PRODUIT SVP")
    private String nom;
	@NotNull(message="le prix est obligatoire")
	@Positive(message="le prix doit etre positif")
    private double prix;
	@NotNull(message="le prix est obligatoire")
	@Positive(message="le prix doit etre positif")
	 private int quantite;



    public CategorieModel getCategorie() {
		return categorie;
	}


	
	private String photo;
   
	
	@ManyToOne
    @JoinColumn(name = "categorie_id")
   @JsonBackReference
	private CategorieModel categorie;

	



	












}

