package com.ecommerce.commande.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
public class ResponsePaiment {
    private UUID utilisateurId;

    private Double montantTotal;
}
