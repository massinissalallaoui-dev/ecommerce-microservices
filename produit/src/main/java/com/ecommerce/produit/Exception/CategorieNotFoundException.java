package com.ecommerce.produit.Exception;

public class CategorieNotFoundException extends RuntimeException {
    public CategorieNotFoundException(Long id) {
        super("Catégorie introuvable : " + id);
    }
}