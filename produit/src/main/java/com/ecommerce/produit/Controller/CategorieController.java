package com.ecommerce.produit.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.produit.Model.CategorieModel;
import com.ecommerce.produit.service.CategorieService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categories")
public class CategorieController {

	private final CategorieService categorieService;

	public CategorieController(CategorieService categorieService) {
		this.categorieService = categorieService;
	}

	@GetMapping
	public ResponseEntity<?> getAllCategorie() {
		List<CategorieModel> categories = categorieService.getAllCategorie();
		if (categories.isEmpty()) {
			return ResponseEntity.ok(Map.of("message", "Aucune catégorie trouvée dans la base de données."));
		}
		return ResponseEntity.ok(categories);
	}

	@PostMapping
	public ResponseEntity<?> createCategorie(@Valid @RequestBody CategorieModel categorie) {
		CategorieModel nouvelleCategorie = categorieService.createCategorie(categorie);
		return ResponseEntity.status(HttpStatus.CREATED).body(nouvelleCategorie);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteCategorie(@PathVariable Long id) {
		try {
			categorieService.deleteCategorie(id);
			return ResponseEntity.noContent().build();
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getCategorieById(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(categorieService.getCategorie(id));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
		}
	}
}
