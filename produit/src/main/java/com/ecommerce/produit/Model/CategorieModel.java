package com.ecommerce.produit.Model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;

@Entity

public class CategorieModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message="il faut fournir un nom pour la categorie  svp")
    private String nomdecategorie;

    @OneToMany(mappedBy = "categorie", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<ProduitModel> produits = new ArrayList<>();

    // Getters et setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNomdecategorie() {
        return nomdecategorie;
    }
    public void setNomdecategorie(String nomdecategorie) {
        this.nomdecategorie = nomdecategorie;
    }

    public List<ProduitModel> getProduits() {
        return produits;
    }
    public void setProduits(List<ProduitModel> produits) {
        this.produits = produits;
    }
}
