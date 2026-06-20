package com.ecommerce.panier.Controller;
/*


import com.ecommerce.panier.Dto.AjouterArticleRequest;
import com.ecommerce.panier.Model.PanierModel;
import com.ecommerce.panier.Service.PanierService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PanierControllerTest {

    @Mock
    private PanierService panierService;

    @InjectMocks
    private PanierController panierController;


    @Test
    void obtenirPanier_retourne200() {
        Long userId = 1L;
        PanierModel panier = new PanierModel();
        panier.setUtilisateurId(userId);

        when(panierService.obtenirPanier(userId)).thenReturn(panier);

        ResponseEntity<?> response = panierController.obtenirPanier(userId);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(panier, response.getBody());
    }


    @Test
    void ajouterArticle_retourne200() {
        Long userId = 1L;
        AjouterArticleRequest req = new AjouterArticleRequest();

        PanierModel panier = new PanierModel();

        when(panierService.ajouterArticle(userId, req)).thenReturn(panier);

        ResponseEntity<?> response = panierController.ajouterArticle(userId, req);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(panier, response.getBody());
    }


    @Test
    void supprimerArticle_retourne200() {
        Long userId = 1L;
        Long articleId = 2L;

        PanierModel panier = new PanierModel();

        when(panierService.supprimerArticle(userId, articleId)).thenReturn(panier);

        ResponseEntity<?> response = panierController.supprimerArticle(userId, articleId);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(panier, response.getBody());
    }


    @Test
    void viderPanier_retourne200() {
        Long userId = 1L;

        PanierModel panier = new PanierModel();

        when(panierService.viderPanier(userId)).thenReturn(panier);

        ResponseEntity<?> response = panierController.viderPanier(userId);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(panier, response.getBody());
    }
}
*/