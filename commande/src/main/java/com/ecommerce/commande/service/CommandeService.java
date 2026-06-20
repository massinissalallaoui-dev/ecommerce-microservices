package com.ecommerce.commande.service;
import com.ecommerce.commande.Client.ProduitClient;
import com.ecommerce.commande.repository.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ecommerce.commande.Client.*;
import com.ecommerce.commande.Model.*;
import com.ecommerce.commande.dto.*;
import com.ecommerce.commande.Exception.CommandeNotFoundException;

@Service
@RequiredArgsConstructor
public class CommandeService {
    private final CommandeRepository commandeRepository;
    private final ProduitClient produitClient;
    private final PanierClient panierClient;

    public CommandeModel creerCommande(UUID id) {
        PanierResponseDTO Panier = panierClient.obtenirPanier(id);

        var lignes = Panier.getArticles().stream().map(a -> {
            ;
            LigneCommande lc = new LigneCommande();
            lc.setNomDeProduit(a.getNomProduit());
            lc.setPrix(a.getPrix());
            lc.setReference(a.getReference());
            lc.setQuantite(a.getQuantite());
            return lc;
        }).collect(Collectors.toList());

        CommandeModel commande = new CommandeModel();
        commande.setUtilisateurId(id);
        commande.setStatut("CREE");
        commande.setLignes(lignes);

        double total = lignes.stream()
                .mapToDouble(l -> l.getPrix() * l.getQuantite())
                .sum();

        commande.setMontantTotal(total);
        panierClient.SupprimerPanier(id);
        return commandeRepository.save(commande);
    }

    public CommandeModel getCommande(Long id) {
        return commandeRepository.findById(id)
                .orElseThrow(() -> new CommandeNotFoundException(id));
    }

    public List<CommandeModel> getAllCommandeOfUtilisateur(UUID idusr) {
        return commandeRepository.findAllByUtilisateurId(idusr);
    }

    public void deleteCommande(Long id) {
        CommandeModel commande = commandeRepository.findById(id)
                .orElseThrow(() -> new CommandeNotFoundException(id));
        commandeRepository.delete(commande);
    }

    public List<CommandeModel> getAllCommande() {
        return commandeRepository.findAll();
    }

    public ResponsePaiment getMontant(Long id) {
        CommandeModel commande = commandeRepository.findById(id)
                .orElseThrow(() -> new CommandeNotFoundException(id));
         ResponsePaiment res=new ResponsePaiment(commande.getUtilisateurId(),commande.getMontantTotal());
        return res;
    }

    public void validerCommande(long id) {
        CommandeModel commande = commandeRepository.findById(id)
                .orElseThrow(() -> new CommandeNotFoundException(id));

        if ("VALIDER".equals(commande.getStatut())) {
            return;
        }

        for (LigneCommande ligne : commande.getLignes()) {
            produitClient.decerementStock(ligne.getReference(), ligne.getQuantite());
        }

        commande.setStatut("VALIDER");
        commandeRepository.save(commande);
    }
}