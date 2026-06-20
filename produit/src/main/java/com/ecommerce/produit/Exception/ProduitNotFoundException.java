package com.ecommerce.produit.Exception;

public class ProduitNotFoundException extends RuntimeException {
    public ProduitNotFoundException(String reference) {
        super("Produit introuvable : " + reference);
    }
}