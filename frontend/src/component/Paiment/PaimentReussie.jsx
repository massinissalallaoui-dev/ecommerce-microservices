import React from "react";
import { CheckCircle } from "lucide-react";
import { useNavigate } from "react-router-dom";
export default function PaiementReussi() {
    const navigate = useNavigate();
  return (
    <div className="min-h-screen bg-green-50 flex items-center justify-center">
      
      <div className="bg-white rounded-2xl shadow-lg p-8 max-w-md w-full text-center">
        
        {/* Icône */}
        <div className="flex justify-center mb-4">
          <CheckCircle className="w-16 h-16 text-green-500" />
        </div>

        {/* Titre */}
        <h1 className="text-2xl font-bold text-green-600 mb-2">
          Paiement réussi
        </h1>

        {/* Message */}
        <p className="text-gray-600 mb-6">
          Merci pour votre commande 🎉 <br />
          Votre paiement a été confirmé avec succès.
        </p>

        {/* Bloc info */}
        <div className="bg-green-100 rounded-lg p-4 mb-6">
          <p className="text-sm text-gray-500">Statut</p>
          <p className="text-green-700 font-semibold">
            ✔ Transaction validée
          </p>
        </div>

        {/* Boutons */}
        <div   className="flex flex-col gap-3">
          <button onClick={() => navigate("/commande")} className="bg-green-500 hover:bg-green-600 text-white py-3 rounded-lg font-semibold transition">
            Voir ma commande
          </button>

          
          
          <button onClick={()=>navigate("/")} className="bg-gray-100 hover:bg-gray-200 text-gray-700 py-3 rounded-lg transition">
            Retour à l’accueil
          </button>
        </div>

      </div>
    </div>
  );
}