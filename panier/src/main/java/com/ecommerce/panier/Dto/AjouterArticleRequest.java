package com.ecommerce.panier.Dto;

import lombok.Data;

@Data
public class AjouterArticleRequest {
    private String ref;
    private int quantite;
}