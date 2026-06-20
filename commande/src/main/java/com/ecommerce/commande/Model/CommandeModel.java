package com.ecommerce.commande.Model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "commandes")
public class CommandeModel {

 @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private UUID utilisateurId;

    private Double montantTotal;

    private String statut; 

    private LocalDateTime dateCreation = LocalDateTime.now();

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<LigneCommande> lignes;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public UUID getUtilisateurId() { return utilisateurId; }
    public void setUtilisateurId(UUID utilisateurId) { this.utilisateurId = utilisateurId; }

    public Double getMontantTotal() { return montantTotal; }
    public void setMontantTotal(Double montantTotal) { this.montantTotal = montantTotal; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }

    public List<LigneCommande> getLignes() { return lignes; }

    public void setLignes(List<LigneCommande> lignes) {
        this.lignes = lignes;
        if (lignes != null)
            lignes.forEach(l -> l.setCommande(this));
    }
}



