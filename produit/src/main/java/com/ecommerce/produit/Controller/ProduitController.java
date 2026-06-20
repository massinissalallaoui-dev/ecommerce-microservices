package com.ecommerce.produit.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.produit.Model.ProduitModel;
import com.ecommerce.produit.service.ProduitService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/produit")
public class ProduitController {

	private final ProduitService produitService;

	public ProduitController(ProduitService produitService) {
		this.produitService = produitService;
	}

	@GetMapping
	public ResponseEntity<?> getAllProduit() {
		List<ProduitModel> produits = produitService.getAllProduits();
		if (produits.isEmpty()) {
			return ResponseEntity.ok(Map.of("message", "Aucun Produit trouvé dans la base de données."));
		}
		return ResponseEntity.ok(produits);
	}

	@PostMapping
	public ResponseEntity<ProduitModel> createProduit(@Valid @RequestBody ProduitModel produit) {
		ProduitModel nouveauProduit = produitService.createProduit(produit);
		return ResponseEntity.status(HttpStatus.CREATED).body(nouveauProduit);
	}

	@DeleteMapping("/{reference}")
	public ResponseEntity<?> deleteProduitByRef(@PathVariable String reference) {
		produitService.deleteProduit(reference);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/{reference}")
	public ResponseEntity<?> getProduitByRef(@PathVariable String reference) {
		try {
			return ResponseEntity.ok(produitService.getProduitById(reference));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
		}
	}

	@PutMapping("/{reference}")
	public ResponseEntity<ProduitModel> updateProduit(@PathVariable String reference, @Valid @RequestBody ProduitModel produit) {
		ProduitModel produitMisAJour = produitService.updateProduit(reference, produit);
		return ResponseEntity.ok(produitMisAJour);
	}

	@GetMapping("/R/{categorieId}")
	public ResponseEntity<?> getByCategorie(@PathVariable Long categorieId) {
		List<ProduitModel> produits = produitService.findByCategorie_Id(categorieId);
		return ResponseEntity.ok(produits);
	}

	@PutMapping("/decrement/{reference}")
	public ResponseEntity<?> decrementProduit(@PathVariable String reference, @RequestBody int quantite) {
		try {
			produitService.decrementerStock(reference, quantite);
			return ResponseEntity.ok().build();
		} catch (RuntimeException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	@GetMapping("/filter")
	public ResponseEntity<List<ProduitModel>> getProduitBetweenPrix(
			@RequestParam double prixMin,
			@RequestParam double prixMax) {
		List<ProduitModel> produits = produitService.filtrerParPrix(prixMin, prixMax);
		return ResponseEntity.ok(produits);
	}
}
