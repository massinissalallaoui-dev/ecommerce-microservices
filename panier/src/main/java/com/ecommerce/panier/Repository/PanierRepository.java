package com.ecommerce.panier.Repository;

import com.ecommerce.panier.Model.PanierModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PanierRepository extends JpaRepository<PanierModel, UUID> {

}
