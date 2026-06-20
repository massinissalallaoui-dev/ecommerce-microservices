
import api from "./axios";

export const postCommande=async()=>{
    return await api.post("api/commandes")
}
export const getCommande=async(id)=>{
    return await api.get(`api/commandes/${id}`)
}

export const getAllCommande=async()=>{
    return await api.get(`api/commandes/user`)
}

