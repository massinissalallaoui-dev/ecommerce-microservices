package com.ecommerce.panier.Service;

import com.ecommerce.panier.Client.ProduitClient;
import com.ecommerce.panier.Dto.AjouterArticleRequest;
import com.ecommerce.panier.Dto.ProduitResponse;
import com.ecommerce.panier.Model.ArticlePanierModel;
import com.ecommerce.panier.Model.PanierModel;
import com.ecommerce.panier.Repository.ArticlePanierRepository;
import com.ecommerce.panier.Repository.PanierRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PanierService {

    private final PanierRepository panierRepository;
    private final ArticlePanierRepository articlePanierRepository;
    private final ProduitClient produitClient;



    public PanierModel obtenirPanier(UUID utilisateurId) {
        return panierRepository.findById(utilisateurId)
                .orElseGet(() -> {
                    PanierModel p = new PanierModel();
                    p.setUtilisateurId(utilisateurId);
                    return panierRepository.save(p);
                });
    }


    public PanierModel ajouterArticle(UUID utilisateurId, List<AjouterArticleRequest> requests) {

        if (requests == null || requests.isEmpty() ) {
            throw new IllegalArgumentException("La liste des articles est vide");
        }
        viderPanier(utilisateurId);
        PanierModel panier = obtenirPanier(utilisateurId);

        for (AjouterArticleRequest request : requests) {

            if (request.getQuantite() <= 0) {
                throw new IllegalArgumentException("Quantité invalide pour " + request.getRef());
            }


            ProduitResponse produit = produitClient.obtenirProduit(request.getRef());

            if (produit == null) {
                throw new RuntimeException("Produit introuvable : " + request.getRef());
            }

            Optional<ArticlePanierModel> articleExistant =
                    panier.getArticles().stream()
                            .filter(a -> a.getReference().equals(produit.getReference()))
                            .findFirst();

            if (articleExistant.isPresent()) {
                ArticlePanierModel article = articleExistant.get();
                article.setQuantite(article.getQuantite() + request.getQuantite());
            } else {
                ArticlePanierModel nouvelArticle = new ArticlePanierModel();
                nouvelArticle.setReference(produit.getReference());
                nouvelArticle.setNomProduit(produit.getNom());
                nouvelArticle.setPrix(produit.getPrix()); // snapshot prix
                nouvelArticle.setQuantite(request.getQuantite());
                nouvelArticle.setPanier(panier);

                panier.getArticles().add(nouvelArticle);
            }
        }

        return panierRepository.save(panier);
    }


    public PanierModel viderPanier(UUID utilisateurId) {
        PanierModel panier = obtenirPanier(utilisateurId);
        panier.getArticles().clear();
        articlePanierRepository.deleteAll();
        return panierRepository.save(panier);
    }
}
