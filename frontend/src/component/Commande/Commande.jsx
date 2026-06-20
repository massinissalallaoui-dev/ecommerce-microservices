import React, { useEffect, useState } from "react";
import { getAllCommande} from "../../api/commandeApi"; 
import { useNavigate } from "react-router";

export default function MesCommandes() {
  const [commandes, setCommandes] = useState([]);
   const navigate = useNavigate();
  useEffect(() => {
    fetchCommandes();
  }, []);

  const fetchCommandes = async () => {
    try {
      const res = await getAllCommande();
      setCommandes(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div className="min-h-screen bg-gray-100 p-6">
      <h1 className="text-3xl font-bold mb-6 text-center">Mes commandes</h1>

      {commandes.map((cmd) => (
        <div
          key={cmd.id}
          className="bg-white rounded-xl shadow-md p-5 mb-6"
        >
          {/* Infos commande */}
          <div className="flex justify-between mb-3">
            <h2 className="font-semibold">Commande #{cmd.id}</h2>
            <span
              className={`px-3 py-1 rounded text-sm ${
                cmd.statut === "VALIDER"
                  ? "bg-green-100 text-green-600"
                  : "bg-yellow-100 text-yellow-600"
              }`}
            >
              {cmd.statut}
            </span>
          </div>

          <p className="text-gray-500 text-sm mb-3">
            {new Date(cmd.dateCreation).toLocaleString()}
          </p>

          {/* Produits */}
          <div className="border-t pt-3">
            {cmd.lignes.map((ligne) => (
              <div
                key={ligne.id}
                className="flex justify-between mb-2"
              >
                <div>
                  <p className="font-medium">{ligne.nomDeProduit}</p>
                  <p className="text-sm text-gray-500">
                    Quantité: {ligne.quantite}
                  </p>
                </div>
                <p>{ligne.prix} €</p>
              </div>
            ))}
          </div>

          {/* Total */}
          <div className="border-t mt-3 pt-3 flex justify-between font-bold">
            <span>Total</span>
            <span>{cmd.montantTotal} €</span>
            {cmd.statut==="CREE"? <button onClick={()=>navigate(`/paiment/${cmd.id}`)} className="bg-green-500 pxy
             hover:bg-green-600 text-white py-3 px-6 rounded-lg font-semibold transition">
             Payer
          </button>:""}
          </div>
        </div>
      ))}
    </div>
  );
}