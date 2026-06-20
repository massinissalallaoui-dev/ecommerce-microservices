import api from "./axios";

export const getAll=()=>{
    return api.get("api/produit")
}