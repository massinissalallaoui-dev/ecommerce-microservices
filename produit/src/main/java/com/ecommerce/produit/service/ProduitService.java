package com.ecommerce.produit.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ecommerce.produit.Model.ProduitModel;
import com.ecommerce.produit.Repository.ProduitRepository;
import com.ecommerce.produit.Exception.ProduitNotFoundException;
import com.ecommerce.produit.Exception.StockInsuffisantException;

@Service
public class ProduitService {

	private final ProduitRepository produitRepository;

	public ProduitService(ProduitRepository produitRepository) {
		this.produitRepository = produitRepository;
	}

	public List<ProduitModel> getAllProduits() {
		return produitRepository.findAll();
	}

	public ProduitModel createProduit(ProduitModel produit) {
		return produitRepository.save(produit);
	}

	public ProduitModel updateProduit(String reference, ProduitModel produitModifie) {
		return produitRepository.findById(reference)
				.map(produit -> {
					produit.setReference(produitModifie.getReference());
					produit.setNom(produitModifie.getNom());
					produit.setPrix(produitModifie.getPrix());
					produit.setQuantite(produitModifie.getQuantite());
					produit.setPhoto(produitModifie.getPhoto());
					return produitRepository.save(produit);
				})
				.orElseThrow(() -> new ProduitNotFoundException(reference));
	}

	public ProduitModel getProduitById(String reference) {
		return produitRepository.findById(reference)
				.orElseThrow(() -> new ProduitNotFoundException(reference));
	}

	public void deleteProduit(String reference) {
		ProduitModel produit = produitRepository.findById(reference)
				.orElseThrow(() -> new ProduitNotFoundException(reference));
		produitRepository.delete(produit);
	}

	public List<ProduitModel> findByCategorie_Id(Long categorieId) {
		return produitRepository.findByCategorie_Id(categorieId);

	}

	public void decrementerStock(String reference, int quantite) {
		produitRepository.findById(reference)
				.map(produit -> {
					int result = produit.getQuantite() - quantite;
					if (result >= 0) {
						produit.setQuantite(result);
						return produitRepository.save(produit);
					} else {
						throw new StockInsuffisantException(
								"Stock insuffisant. Il ne reste que " + produit.getQuantite() + " unité(s)."
						);
					}
				})
				.orElseThrow(() -> new ProduitNotFoundException(reference));
	}

	public List<ProduitModel> filtrerParPrix(double prixMin, double prixMax) {
		if (prixMin < 0 || prixMax < 0) {
			throw new IllegalArgumentException("Les prix ne peuvent pas être négatifs");
		}
		if (prixMin > prixMax) {
			throw new IllegalArgumentException("prixMin ne peut pas être supérieur à prixMax");
		}
		return produitRepository.findByPrixBetween(prixMin, prixMax);
	}
}