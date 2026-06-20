package com.ecommerce.paiment.Model;

import lombok.Data;

@Data
public class PaimentModel {
    private Long utilisateurId;
    private Long commandeId;
    private String device;
    private Long Montant;

}
