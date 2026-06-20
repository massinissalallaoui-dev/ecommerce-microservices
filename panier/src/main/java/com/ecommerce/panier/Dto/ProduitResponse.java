package com.ecommerce.panier.Dto;


import lombok.Data;

@Data
public class ProduitResponse {
    private String reference;
    private String nom;
    private double prix;
}
