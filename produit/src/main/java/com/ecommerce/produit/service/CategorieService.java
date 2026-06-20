package com.ecommerce.produit.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ecommerce.produit.Repository.CategoryRepository;
import com.ecommerce.produit.Model.CategorieModel;
import com.ecommerce.produit.Exception.CategorieNotFoundException;

@Service
public class CategorieService {

	private final CategoryRepository categorieRepository;

	public CategorieService(CategoryRepository categorieRepository) {
		this.categorieRepository = categorieRepository;
	}

	public List<CategorieModel> getAllCategorie() {
		return categorieRepository.findAll();
	}

	public CategorieModel getCategorie(Long id) {
		return categorieRepository.findById(id)
				.orElseThrow(() -> new CategorieNotFoundException(id));
	}

	public CategorieModel createCategorie(CategorieModel categorie) {
		return categorieRepository.save(categorie);
	}

	public void deleteCategorie(Long id) {
		categorieRepository.findById(id)
				.orElseThrow(() -> new CategorieNotFoundException(id));
		categorieRepository.deleteById(id);
	}
}