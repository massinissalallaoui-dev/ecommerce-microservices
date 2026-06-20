import { Link, useNavigate } from "react-router-dom";
import { useSelector } from "react-redux"
import { useState } from "react";
import LoginModal from "../Pages/LoginModal";
import UserDropdown from "../Pages/UserDropdown";  




export const Navbar=({cart})=>{
  
    const isConnected=useSelector(state=>state.connexion.isConnected);
    const produit=useSelector( state=>state.produit.produit);
    const [search,setSearch]=useState("")
    const [openLogin, setOpenLogin] = useState(false);
    const [openUserMenu, setOpenUserMenu] = useState(false);
const categorie=useSelector(state=>state.categorie.categorie);
const navigate=useNavigate();
const suggestions=produit.filter(p=>p.nom.toLowerCase().startsWith(search.toLowerCase())).slice(0,5);

    return (
        <div>
        <div class="bg-black text-gray-300 text-sm">
  <div class="w-full mx-auto flex justify-between px-4 py-2">
    <div class="flex gap-6">
      <span>🚚 Livraison rapide</span>
      <span>🔒 Paiement sécurisé</span>
      <span>📞 Support 24/7</span>
    </div>
    <div class="flex items-center gap-2">
      🇫🇷 FR | €
    </div>
  </div>
</div>


<nav class="bg-black shadow-lg">
  <div class="max-w-7xl mx-auto px-4">
    <div class="flex items-center justify-between py-4 gap-6">

   
      <div onClick={()=>navigate("/")} class="text-2xl font-bold text-yellow-500 tracking-wide cursor-pointer">
      
        OSOO
      </div>

      
      <div class="flex-1 relative">
        <div class="flex rounded-full overflow-hidden border border-yellow-500">
          <input
            type="text"
             value={search} 
            placeholder="Rechercher des produits, marques..."
            class="w-full px-4 py-2 outline-none"
            onChange={(e)=>setSearch(e.target.value)}
          />
            {search && suggestions.length > 0 && (
    <div className="absolute top-14 w-full bg-white text-black rounded-xl shadow-xl border border-gray-200 max-h-64 overflow-y-auto z-50">
      {suggestions.map((p, index) => (
          <Link to={`/produit/${p.reference}`}
          onClick={()=>setSearch("")}>
        <div
          key={index}
        
          className="px-4 py-3 hover:bg-yellow-100 cursor-pointer transition duration-200 border-b last:border-none"
        >
          {p.nom}
        </div>
        </Link>
      ))}
    </div>
  )}
          <button class="bg-yellow-500 px-5 text-black font-semibold">
            🔍
          </button>
        </div>
      </div>

      
      <div class="flex items-center gap-6 text-gray-200">
        <div 
        
        >{isConnected? <div onClick={() => setOpenUserMenu(true)}
        class="hover:text-yellow-500 cursor-pointer">👤Utilisateur
        </div>:
        <div onClick={() => setOpenLogin(true)}
        class="hover:text-yellow-500 cursor-pointer"
        
        
        >Se connecter</div>}</div>
        <UserDropdown
  open={openUserMenu}
  setOpen={setOpenUserMenu}
/>
        {openLogin && <LoginModal setOpenLogin={setOpenLogin}/> }
        <div class="hover:text-yellow-500 cursor-pointer">❤️ Favoris</div>
        <div class="relative hover:text-yellow-500 cursor-pointer">
         <Link to={`/Panier`}>
          🛒 Panier
          </Link>
          <span
            class="absolute -top-2 -right-3 bg-red-600 text-xs rounded-full px-2"
          >
           {cart && cart.length > 0 ? cart.length : " "}
          </span>
        </div>
      </div>

    </div>
  </div>
<div className="relative">
  <button className="px-4 py-2 w-full  bg-black text-gray-300 font-medium rounded hover:bg-gray-800 group">
    ☰ Catégories
     <div className="flex hidden group-hover:block">
    <div className="p-4 flex flex-col gap-2">
   
      {categorie.map((c)=>
    <Link to={`/categorie/${c.id}`}>
      <div  key={c.id} className="p-2 bg-gray-100 rounded cursor-pointer hover:bg-gray-200 text-gray-950">{c.nomdecategorie}</div>
      </Link>
    )}
    
    </div>
  </div>
  </button>

 
</div>

</nav>
</div>
    )
}