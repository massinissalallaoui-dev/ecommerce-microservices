package com.ecommerce.utilisateur.Dto;

import java.util.UUID;

public class ResponseUtilisateur {
    private UUID id;
    private String nom;
    private String email;


    public ResponseUtilisateur() {}

    public ResponseUtilisateur(UUID id,String nom, String email) {
        this.id=id;
        this.nom = nom;
        this.email = email;
       
    }
    public UUID getId(){
        return id;
    }
    public void setId(UUID id){
     this.id=id;
    }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    
}

    

