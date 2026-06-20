import React, { useState } from "react";
import { loadStripe } from "@stripe/stripe-js";
import { postPaiment } from "../../api/paimentApi";
import { useParams } from "react-router-dom";
import { getCommande } from "../../api/commandeApi";
import {
  Elements,
  CardElement,
  useStripe,
  useElements,
} from "@stripe/react-stripe-js";
import PaiementReussi from "./PaimentReussie";



const stripePromise = loadStripe("pk_test_51T4YZJRxSMBtPzXrUl8o53QEtM9hJ9cl4G37ukVrEPYbsWgiYdNr5Pc8jc9YfSiKViNxW03sQB0LyczjcRyQIOGY00nf4es4mt");

function CheckoutForm() {
  const {id}=useParams(); 
  
  const stripe = useStripe();
  const elements = useElements();
  const[clientSecret,setClientSecret]=useState("");
 const [loading, setLoading] = useState(false);
   const [error, setError] = useState("");
    const [success, setSuccess] = useState(false);
  const [paymentcree, setPaymentcree] = useState(false);
  const [montant, setMontant] = useState(0);
  const PaymentData={idCommande:id,Device:"eur"}
  
  
  
 const creePaiement = async () => {
  try {
    // 1. Créer le paiement
    const response = await postPaiment(PaymentData);
    setClientSecret(response.data.ClientSecret);

    // 2. Récupérer la commande
    const commande =  await getCommande(id);
    setMontant(commande.data.montantTotal);

    // 3. Afficher le formulaire
    setPaymentcree(true);

  } catch (err) {
    setError("Erreur lors de la création du paiement");
    console.error(err);
  }
};
  const payer = async () => {
  // Si Stripe ou Elements ne sont pas encore chargés, ou si un paiement est déjà en cours, on ne fait rien
  if (!stripe || !elements || loading) return;

  // On active le mode "loading" pour désactiver le bouton et afficher un état de chargement
  setLoading(true);

  // On réinitialise l'erreur avant de tenter le paiement pour éviter d'afficher une ancienne erreur
  setError("");

  try {
    // On récupère l'élément CardElement du formulaire Stripe
    const cardElement = elements.getElement(CardElement);

    // Vérifie que CardElement existe
    // Si jamais il est null (rare mais possible), on affiche une erreur et on arrête
    if (!cardElement) {
      setError("Carte invalide"); // Message visible à l'utilisateur
      return; // On sort de la fonction pour ne pas continuer
    }

    // On appelle Stripe pour confirmer le paiement avec le clientSecret récupéré du backend
    const result = await stripe.confirmCardPayment(clientSecret, {
      payment_method: {
        card: cardElement, // On passe la carte saisie par l'utilisateur
      },
    });

    // Si Stripe renvoie une erreur (ex: carte refusée)
    if (result.error) {
      setError(result.error.message); // On affiche le message d'erreur Stripe
    } 
    // Si le paiement est réussi
    else if (result.paymentIntent?.status === "succeeded") {
      setSuccess(true); // On passe le statut à succès pour afficher l'écran de confirmation
    }
    
  } catch (err) {
    // Si une erreur inattendue survient (ex: problème réseau)
    setError("Erreur lors du paiement"); // Message générique pour l'utilisateur
    console.error(err); // On log l'erreur dans la console pour debug
  } finally {
    // À la fin du try/catch, on désactive le loading pour réactiver le bouton
    setLoading(false);
  }
};
      if (success) {
        return (
            <PaiementReussi/>
        );
    }
    

      return(
         <div className=" relative flex flex-col items-center  min-h-screen bg-gray-100">
            <h2 className="text-3xl">Paiement </h2>

           {!paymentcree&& <button  className="relative top-7 bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded" onClick={creePaiement}>
               Payer par CB
            </button>}
          {paymentcree ?

            <div className="relative w-full max-w-md bg-white rounded-2xl shadow-md p-5">

                <h2 className="text-xl font-semibold mb-4">
                    Paiement sécurisé
                </h2>

                {/* Total */}
                <div className="bg-gray-50 p-4 rounded-lg mb-4">
                    <p className="text-gray-600 text-sm">Total</p>
                    <p className="text-2xl font-bold">{montant} €</p>
                </div>

                {/* Card */}
                <div className="p-3 border border-gray-300 rounded-lg bg-white focus-within:border-orange-500 mb-3">
                    <CardElement
                        options={{
                            style: {
                                base: {
                                    fontSize: "16px",
                                    color: "#1f2937",
                                    "::placeholder": {
                                        color: "#9ca3af"
                                    }
                                },
                                invalid: {
                                    color: "#ef4444"
                                }
                            }
                        }}
                    />
                </div>

                {/* Error */}
                {error && (
                    <p className="text-red-500 text-sm mb-3">
                        {error}
                    </p>
                )}

                {/* Button */}
                <button
                    onClick={payer}
                    disabled={loading}
                    className={`w-full py-3 rounded-lg text-white font-semibold transition 
                        ${loading 
                            ? "bg-gray-400 cursor-not-allowed" 
                            : "bg-orange-500 hover:bg-orange-600"
                        }`}
                >
                    {loading ? "Paiement en cours..." : "Payer maintenant"}
                </button>

                <p className="text-xs text-gray-400 text-center mt-3">
                    🔒 Paiement sécurisé via Stripe
                </p>

            </div>
        :""}
        </div>
      );


}




export default function PaymentPage() {
    return (
        <Elements stripe={stripePromise}>
            <CheckoutForm />
        </Elements>
    );
}