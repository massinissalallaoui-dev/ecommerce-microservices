package com.ecommerce.commande.dto;

import java.util.UUID;

public class utilisateurPrincipal {


    private String email;
    private UUID id;

    public utilisateurPrincipal(UUID id, String email) {
        this.id = id;
        this.email = email;
    }

    public String getEmail() {
            return email;
    }
    public void setEmail(String email)
    {this.email = email;}
    public UUID getId()
    {return id;}
    public void setId(UUID id)
    {this.id = id;}
}

