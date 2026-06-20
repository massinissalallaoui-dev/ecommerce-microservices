package com.ecommerce.commande.dto;

import java.util.List;
import java.util.UUID;

public class PanierResponseDTO {

    private UUID utilisateurId;
    private List<ArticlesDto> articles;

    public PanierResponseDTO() {
    }

    public PanierResponseDTO(UUID utilisateurId, List<ArticlesDto> articles) {
        this.utilisateurId = utilisateurId;
        this.articles = articles;
    }

    public UUID getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(UUID utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public List<ArticlesDto> getArticles() {
        return articles;
    }

    public void setArticles(List<ArticlesDto> articles) {
        this.articles = articles;
    }
}