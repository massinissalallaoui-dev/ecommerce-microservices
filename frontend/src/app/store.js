import { configureStore } from '@reduxjs/toolkit'
import produitReducer from "../features/Produit/produitSlice";
import categorieReducer from "../features/Categorie/categorieSlice";
import ConnexionReducer from "../features/User/connexionSlice";

export const store= configureStore(  
    {reducer:{ 
         produit: produitReducer,
         categorie:categorieReducer,
         connexion:ConnexionReducer,

    }    },

)   
