 import { useState } from "react"
import { CreeCompte } from "../../../api/usersApi";

import {  useNavigate } from "react-router";

export const SignIn=()=>{
    const navigate=useNavigate();
    
    const[email,setEmail]=useState("");
  const[mdps,setMdps]=useState("");
  const[nom,setNom]=useState("");
 
    const Compte=async(e)=>{
         e.preventDefault();
         try{
         const res=await CreeCompte(nom,email,mdps);
         
          
         navigate("/");
         }catch(err){
            console.error(err)
         }
        
        
        }

    return(
       <div className="min-h-screen bg-gradient-to-br from-black via-gray-900 to-black">
  <form onSubmit={Compte}>
    
    {/* Header */}
    <div className="h-32 flex justify-center items-center border-b border-yellow-500/30 shadow-lg">
      <h1 className="text-yellow-400 text-6xl font-extrabold tracking-wide">
        EliteShop
      </h1>
    </div>

    {/* Form Container */}
    <div className="flex justify-center items-center py-16 px-4">
      <div className="w-full max-w-md bg-white/10 backdrop-blur-lg border border-white/20 rounded-3xl p-10 shadow-2xl">
        
        <h1 className="text-white text-4xl font-bold text-center mb-10">
          Nouveau Client
        </h1>

        {/* Name */}
        <input
          type="text"
          placeholder="Nom"
          className="w-full mb-5 px-4 py-3 rounded-xl bg-white/20 border border-white/20 text-white placeholder-gray-300 focus:outline-none focus:ring-2 focus:ring-yellow-400"
          onChange={(e) => setNom(e.target.value)}
        />

        {/* Email */}
        <input
          type="email"
          placeholder="Email"
          className="w-full mb-5 px-4 py-3 rounded-xl bg-white/20 border border-white/20 text-white placeholder-gray-300 focus:outline-none focus:ring-2 focus:ring-yellow-400"
          onChange={(e) => setEmail(e.target.value)}
        />

        {/* Password */}
        <input
          type="password"
          placeholder="Mot de passe"
          className="w-full mb-6 px-4 py-3 rounded-xl bg-white/20 border border-white/20 text-white placeholder-gray-300 focus:outline-none focus:ring-2 focus:ring-yellow-400"
          onChange={(e) => setMdps(e.target.value)}
        />

        {/* Button */}
        <button
          type="submit"
          className="w-full bg-yellow-400 text-black font-bold py-3 rounded-xl hover:bg-yellow-500 transition duration-300 shadow-lg shadow-yellow-500/30"
        >
          Créer un Compte
        </button>

      </div>
    </div>
  </form>
</div>
    )
}