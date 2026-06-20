package com.ecommerce.utilisateur.Dto;

import java.util.UUID;

public class utilisateurPrincipal {

    private UUID id;
    private String email;

    public utilisateurPrincipal(UUID id, String email) {
        this.id = id;
        this.email = email;
    }

    public UUID getId() { return id; }
    public String getEmail() { return email; }
}
