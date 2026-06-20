package com.ecommerce.commande.dto;

import lombok.Data;

import java.util.List;
@Data
public class CreationCommandeRequest {
	


		public CreationCommandeRequest() {
			// TODO Auto-generated constructor stub
		}
		private Long utilisateurId;
	    private List<Article> articles;

	    public static class Article {
	        public String reference;
            public Integer quantite;
	        public Double prixUnitaire;
	    }
	}


