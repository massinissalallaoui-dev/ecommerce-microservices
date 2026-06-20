package com.ecommerce.produit.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.produit.Model.CategorieModel;

public interface CategoryRepository extends JpaRepository<CategorieModel, Long>{
	
}


