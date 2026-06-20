package com.ecommerce.panier.Repository;

import com.ecommerce.panier.Model.ArticlePanierModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ArticlePanierRepository extends JpaRepository<ArticlePanierModel, UUID> {
}
