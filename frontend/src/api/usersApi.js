import api from "./axios"



export const getConnex=async(email,mdps)=>{
    return await api.post("api/users/login",{
        email:email,
        motDePasse:mdps
    })  
}
export const CreeCompte=async(nom,email,mdps)=>{
    return await api.post("api/users/register",{
       nom:nom,
       email:email,
       motDePasse:mdps  
    })}

    export const getUser=async()=>{
        return await api.get("api/users/me");
    
    }
    export const updateUser=async(id,nom,email)=>{return await api.put(`api/users/${id}`,
        
        { nom:nom, email:email  });
    }
    export const updatePassword=async(id,Amdps,Nmdps)=>{
       return await api.put(`api/users/Motdepasse/${id}`,
       {AncienMotDePasse:Amdps,NouveauMotDePasse:Nmdps});
    }

