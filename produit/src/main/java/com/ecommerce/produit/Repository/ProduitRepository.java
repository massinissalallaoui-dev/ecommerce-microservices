package com.ecommerce.produit.Repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.produit.Model.*;

public interface ProduitRepository extends JpaRepository<ProduitModel, String>
{
	 List<ProduitModel> findByCategorie_Id(Long categorieId);
	List<ProduitModel> findByPrixBetween(double prixMin, double prixMax);

}
