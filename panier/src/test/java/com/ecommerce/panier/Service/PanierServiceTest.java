package com.ecommerce.panier.Service;
/*


import com.ecommerce.panier.Client.ProduitClient;
import com.ecommerce.panier.Dto.AjouterArticleRequest;
import com.ecommerce.panier.Dto.ProduitResponse;
import com.ecommerce.panier.Model.ArticlePanierModel;
import com.ecommerce.panier.Model.PanierModel;
import com.ecommerce.panier.Repository.ArticlePanierRepository;
import com.ecommerce.panier.Repository.PanierRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PanierServiceTest {

    @Mock
    private PanierRepository panierRepository;

    @Mock
    private ArticlePanierRepository articlePanierRepository;

    @Mock
    private ProduitClient produitClient;

    @InjectMocks
    private PanierService panierService;


    @Test
    void obtenirPanier_creeNouveauPanierSiAbsent() {
        Long userId = 1L;

        when(panierRepository.findById(userId)).thenReturn(Optional.empty());
        when(panierRepository.save(any(PanierModel.class))).thenAnswer(i -> i.getArgument(0));

        PanierModel panier = panierService.obtenirPanier(userId);

        assertNotNull(panier);
        assertEquals(userId, panier.getUtilisateurId());
        verify(panierRepository).save(any());
    }


    @Test
    void ajouterArticle_ajouteCorrectement() {
        Long userId = 1L;

        PanierModel panier = new PanierModel();
        panier.setUtilisateurId(userId);

        AjouterArticleRequest req = new AjouterArticleRequest();
        req.setRef("ABC123");
        req.setQuantite(2);

        ProduitResponse produit = new ProduitResponse();
        produit.setReference("ABC123");
        produit.setNom("Produit Test");
        produit.setPrix(99.99);

        when(panierRepository.findById(userId)).thenReturn(Optional.of(panier));
        when(produitClient.obtenirProduit("ABC123")).thenReturn(produit);
        when(articlePanierRepository.save(any())).thenAnswer(i -> i.getArgument(0));
        when(panierRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        PanierModel result = panierService.ajouterArticle(userId, req);

        assertEquals(1, result.getArticles().size());
        assertEquals("ABC123", result.getArticles().get(0).getReference());
    }


    @Test
    void supprimerArticle_supprimeCorrectement() {
        Long userId = 1L;
        Long articleId = 10L;

        PanierModel panier = new PanierModel();
        panier.setUtilisateurId(userId);

        ArticlePanierModel article = new ArticlePanierModel();
        article.setId(articleId);
        panier.getArticles().add(article);

        when(panierRepository.findById(userId)).thenReturn(Optional.of(panier));
        when(panierRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        PanierModel result = panierService.supprimerArticle(userId, articleId);

        assertTrue(result.getArticles().isEmpty());
        verify(articlePanierRepository).deleteById(articleId);
    }


    @Test
    void viderPanier_supprimeTousLesArticles() {
        Long userId = 1L;

        PanierModel panier = new PanierModel();
        panier.setUtilisateurId(userId);
        panier.getArticles().add(new ArticlePanierModel());
        panier.getArticles().add(new ArticlePanierModel());

        when(panierRepository.findById(userId)).thenReturn(Optional.of(panier));
        when(panierRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        PanierModel result = panierService.viderPanier(userId);

        assertTrue(result.getArticles().isEmpty());
        verify(articlePanierRepository).deleteAll();
    }
}

*/