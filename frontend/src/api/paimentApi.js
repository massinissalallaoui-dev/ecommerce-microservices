import api from "./axios"


export const postPaiment=async(paimentData)=>{
    return await api.post("paiement/cree", paimentData)
}
