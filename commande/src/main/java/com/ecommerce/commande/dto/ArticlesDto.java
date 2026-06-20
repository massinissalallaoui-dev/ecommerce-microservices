package com.ecommerce.commande.dto;

public class ArticlesDto {

    private Long id;
    private String reference;
    private Integer quantite;
    private Double prix;
    private String nomProduit;

    public ArticlesDto() {
    }

    public ArticlesDto(Long id, String reference, Integer quantite, Double prix, String nomProduit) {
        this.id = id;
        this.reference = reference;
        this.quantite = quantite;
        this.prix = prix;
        this.nomProduit = nomProduit;
    }

    public Long getId() {
        return id;
    }

    public String getReference() {
        return reference;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public Double getPrix() {
        return prix;
    }

    public String getNomProduit() {
        return nomProduit;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    public void setNomProduit(String nomProduit) {
        this.nomProduit = nomProduit;
    }
}