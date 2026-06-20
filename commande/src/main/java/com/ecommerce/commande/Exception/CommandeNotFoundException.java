package com.ecommerce.commande.Exception;

public class CommandeNotFoundException extends RuntimeException {
    public CommandeNotFoundException(Long id) {
        super("Commande introuvable : " + id);
    }
}