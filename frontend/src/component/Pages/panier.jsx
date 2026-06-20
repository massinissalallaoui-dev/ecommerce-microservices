import { useSelector } from "react-redux";
import { postPanier } from "../../api/panierApi";
import { useNavigate } from "react-router-dom";
import { postCommande } from "../../api/commandeApi";
import { useState } from "react";
import { Loader } from "../../loader/loader";
export const  Panier=({ cart, removeProduct,clearCart })=>{  
  const navigate=useNavigate();
  const [loading, setLoading] = useState(false);
   const isConnected=useSelector(state=>state.connexion.isConnected);
  const totalGeneral =  cart.reduce((acc, item) => acc + item.prix * item.qtt, 0);
  const panierRequest = cart.map(item => ({
    ref: item.reference,
    quantite: item.qtt
  }));
 const handlePostCommande = async (e) => {
   e.preventDefault();
   if(isConnected){
    setLoading(true);
   await handlePostPanier(e);

   try{
    const commande=await postCommande();
      const idCommande=commande.data.id;
     
    console.log("COMMANDE CHARGER");
     

    clearCart();
   navigate(`/paiment/${idCommande}`);
     }
      catch(err){console.error(err);
   }finally{setLoading(false);}

  }else{navigate("/register");
   }
  }
   const handlePostPanier = async (e) => {
   e.preventDefault();
   if(isConnected){
   try{
    
  await postPanier(panierRequest);
  console.log("PANIER CHARGER");
  
   }
 
   catch(err){console.error(err); 
   }}else{navigate("/register");}}

  
    return(
      loading ? (<Loader/>):(
 <div className="min-h-screen bg-gray-100 p-8">
      <h1 className="text-3xl font-bold mb-8 text-center">🛒 Mon Panier</h1>

      <div className="max-w-5xl mx-auto bg-white shadow-xl rounded-2xl p-6">
        {cart.length === 0 ? (
          <p className="text-center text-gray-500">Votre panier est vide</p>
        ) : (
          <>
            <div className="space-y-6 max-h-[500px] overflow-y-auto pr-2">
              {cart.map((item, index) => (
                <div
                  key={index}
                  className="flex items-center justify-between border-b pb-4"
                >
                  
                  <div className="flex items-center gap-4">
                    <img
                      src={item.photo}
                      alt={item.nom}
                      className="w-20 h-20 object-cover rounded-xl shadow-md"
                    />

                    <div>
                      <h2 className="text-lg font-semibold">{item.nom}</h2>
                      <p className="text-gray-500 text-sm">
                        Réf: {item.reference}
                      </p>
                      <p className="text-blue-600 font-bold">
                        {item.prix} €
                      </p>
                    </div>
                  </div>

                  
                  <div className="text-center">
                    <p className="text-sm text-gray-500">Quantité</p>
                    <p className="font-semibold">{item.qtt}</                                          p>
                  </div>

                  <div className="text-right">
                    <p className="text-sm text-gray-500">Total</p>
                    <p className="font-bold text-lg">
                      {item.prix * item.qtt} €
                    </p>
                  </div>

                  
                  <button
                    onClick={() => removeProduct(item.reference)}
                    className="bg-red-500 hover:bg-red-600 text-white px-4 py-2 rounded-xl transition"
                  >
                    Supprimer
                  </button>
                </div>
              ))}
            </div>

            
            <div className="mt-8 flex justify-between items-center border-t pt-6">
              <h2 className="text-2xl font-bold">Total Général</h2>
              <p className="text-2xl font-bold text-green-600">
                {totalGeneral}€
              </p>
            </div>

        
            <button onClick={handlePostCommande} className="mt-6 w-full bg-yellow-400 hover:bg-yellow-700 text-white py-3 rounded-2xl text-lg font-semibold transition">
              Passer Au Paiement
            </button>
             {isConnected? <button onClick={handlePostPanier} className="mt-6 w-full bg-green-400 hover:bg-green-700 text-white py-3 rounded-2xl text-lg font-semibold transition">
              Enregistrer le panier et revenir apres
            </button>:""}
          </>
        )}
      </div>
    </div>
      )

    )




  }