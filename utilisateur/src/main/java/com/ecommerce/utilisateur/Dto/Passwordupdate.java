package com.ecommerce.utilisateur.Dto;


public class Passwordupdate {

    String AncienMotDePasse;
    String NouveauMotDePasse;
    public Passwordupdate(String AncienMotDePasse, String NouveauMotDePasse) {
        this.AncienMotDePasse = AncienMotDePasse;
        this.NouveauMotDePasse = NouveauMotDePasse;
    }

    public String getAncienMotDePasse() {
        return this.AncienMotDePasse;
    }

    public String getNouveauMotDePasse() {
        return this.NouveauMotDePasse;
    }

    public void setAncienMotDePasse( String ancienMotDePasse) {
        this.AncienMotDePasse = ancienMotDePasse;
    }

    public void setNouveauMotDePasse( String nouveauMotDePasse) {
        this.NouveauMotDePasse = nouveauMotDePasse;
    }
}
