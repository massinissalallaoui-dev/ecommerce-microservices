package com.ecommerce.utilisateur.Dto;

public class UpdateUtilisateurRequest {
    private String nom;
	    private String email;

        public UpdateUtilisateurRequest(String nom,String email,String motDePasse){
    this.nom=nom;
    this.email=email;

} 
public UpdateUtilisateurRequest(){
    
}


  public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    

}
    

