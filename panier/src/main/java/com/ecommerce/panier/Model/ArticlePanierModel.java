package com.ecommerce.panier.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArticlePanierModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;
    private int quantite;
    private double prix;
    private String nomProduit;

    @ManyToOne
    @JoinColumn(name = "panier_utilisateur_id")
    @JsonBackReference
    private PanierModel panier;
}