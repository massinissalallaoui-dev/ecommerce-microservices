
import api from "./axios"


export const postPanier=async(simplifedcart)=>{
    return await api.post("panier/ajouter",
        simplifedcart)
}
