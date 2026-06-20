import { useParams, Link } from "react-router-dom";
import { useSelector } from "react-redux";
import { Navbar } from "../Navbar/Navbar";

export default function ProduitDetail({addProduct}) {
  const { reference } = useParams();
  const produits=useSelector((state)=>state.produit.produit);
  const produit = useSelector((state) =>
    state.produit.produit.find((p) => p.reference === reference)
);


  if (!produit) {
    return (
      <p className="text-center mt-10 text-red-500">
        Produit introuvable
      </p>
    );
  }


  return (
   <div className="min-h-screen bg-gray-100 py-10 px-6">
  <div className="max-w-7xl mx-auto flex gap-10">


    <div className="w-2/3 bg-white rounded-2xl shadow-xl p-8">

      <Link
        to="/"
        className="text-blue-600 hover:text-blue-800 transition mb-6 inline-block"
      >
        ← Retour
      </Link>

      <div className="flex justify-center mb-8">
        <img
          src={produit.photo}
          alt={produit.nom}
          className="w-96 h-96 object-contain rounded-xl"
        />
      </div>

      <h1 className="text-4xl font-bold text-gray-800 mb-4">
        {produit.nom}
      </h1>

      <p className="text-gray-600 leading-relaxed mb-6">
        Description du produit propre et bien structurée.
        Texte fluide avec bonne lisibilité.
      </p>

      <p className="text-3xl font-bold text-green-600 mb-8">
        {produit.prix} €
      </p>

      <button
        onClick={() => addProduct(produit)}
        className="bg-yellow-500 hover:bg-yellow-600 text-white px-8 py-3 rounded-xl font-semibold transition duration-300 shadow-md"
      >
        Ajouter au panier
      </button>
    </div>


  
    <div className="w-1/3 bg-white rounded-2xl shadow-xl p-6 h-[800px] overflow-y-auto">

      <h2 className="text-2xl font-bold text-center text-yellow-500 mb-8">
        Produits similaires
      </h2>

      <div className="space-y-6">
        {produits.map((p) => (
          <div
            key={p.reference}
            className="bg-gray-50 rounded-xl shadow-md p-5 hover:shadow-xl transition duration-300"
          >
            <Link to={`/produit/${p.reference}`}>
              <img
                src={p.photo}
                alt={p.nom}
                className="w-full h-48 object-contain mb-4 rounded-lg"
              />
            </Link>

            <h3 className="text-lg font-semibold mb-2">
              {p.nom}
            </h3>

            <div className="flex justify-between items-center">
              <span className="text-xl font-bold text-green-600">
                {p.prix} €
              </span>

              <button
                onClick={() => addProduct(p)}
                className="bg-yellow-500 hover:bg-yellow-600 text-white px-4 py-2 rounded-lg transition"
              >
                Ajouter
              </button>
            </div>
          </div>
        ))}
      </div>

    </div>
  </div>
</div>
  );
}