import { useEffect } from "react"
import { useDispatch, useSelector } from "react-redux"
import { getAllProduit } from "../../features/Produit/produitSlice";
import { getAllGategorie } from "../../features/Categorie/categorieSlice";
import "../Produit/ProduitComponent.css"
import { Link } from "react-router-dom";
import { Loader } from "../../loader/loader";
import { Navbar } from "../Navbar/Navbar";



import { Publicite } from "../Pub/publicite";




const ProduitComponent=({addProduct,clearCart} )=>{

const dispatch=useDispatch();
const loading =useSelector(state=>state.produit.loading)
const produit=useSelector( state=>state.produit.produit);

useEffect(() => {
    dispatch(getAllGategorie());
  }, [dispatch]);



 useEffect(() => {
    dispatch(getAllProduit());
  }, [dispatch]);
  if (loading) {
    return <Loader/>;
  }

return(
    <div className="page w-full overflow-hidden"> 
     
 
    <Publicite/>

        
    <ul id="Cards"  >
    {produit.map((p)=>
    <li>

      

<div id="Card"
class="w-full max-w-sm h-80 bg-gray-100 bg-neutral-primary-soft  p-6 border border-default rounded-base shadow-xs ">
   <Link to={`/produit/${p.reference}`}>
    
        <img class="rounded-base mb-6 h-28" src={p.photo} ></img></Link>
    <div>
        <div class="flex items-center space-x-3 mb-6">
            <div class="flex items-center space-x-1 rtl:space-x-reverse">
                <svg class="w-5 h-5 text-fg-yellow" aria-hidden="true" xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 24 24"><path d="M13.849 4.22c-.684-1.626-3.014-1.626-3.698 0L8.397 8.387l-4.552.361c-1.775.14-2.495 2.331-1.142 3.477l3.468 2.937-1.06 4.392c-.413 1.713 1.472 3.067 2.992 2.149L12 19.35l3.897 2.354c1.52.918 3.405-.436 2.992-2.15l-1.06-4.39 3.468-2.938c1.353-1.146.633-3.336-1.142-3.477l-4.552-.36-1.754-4.17Z"/></svg>
                <svg class="w-5 h-5 text-fg-yellow" aria-hidden="true" xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 24 24"><path d="M13.849 4.22c-.684-1.626-3.014-1.626-3.698 0L8.397 8.387l-4.552.361c-1.775.14-2.495 2.331-1.142 3.477l3.468 2.937-1.06 4.392c-.413 1.713 1.472 3.067 2.992 2.149L12 19.35l3.897 2.354c1.52.918 3.405-.436 2.992-2.15l-1.06-4.39 3.468-2.938c1.353-1.146.633-3.336-1.142-3.477l-4.552-.36-1.754-4.17Z"/></svg>
                <svg class="w-5 h-5 text-fg-yellow" aria-hidden="true" xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 24 24"><path d="M13.849 4.22c-.684-1.626-3.014-1.626-3.698 0L8.397 8.387l-4.552.361c-1.775.14-2.495 2.331-1.142 3.477l3.468 2.937-1.06 4.392c-.413 1.713 1.472 3.067 2.992 2.149L12 19.35l3.897 2.354c1.52.918 3.405-.436 2.992-2.15l-1.06-4.39 3.468-2.938c1.353-1.146.633-3.336-1.142-3.477l-4.552-.36-1.754-4.17Z"/></svg>
                <svg class="w-5 h-5 text-fg-yellow" aria-hidden="true" xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 24 24"><path d="M13.849 4.22c-.684-1.626-3.014-1.626-3.698 0L8.397 8.387l-4.552.361c-1.775.14-2.495 2.331-1.142 3.477l3.468 2.937-1.06 4.392c-.413 1.713 1.472 3.067 2.992 2.149L12 19.35l3.897 2.354c1.52.918 3.405-.436 2.992-2.15l-1.06-4.39 3.468-2.938c1.353-1.146.633-3.336-1.142-3.477l-4.552-.36-1.754-4.17Z"/></svg>
                <svg class="w-5 h-5 text-fg-yellow" aria-hidden="true" xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 24 24"><path d="M13.849 4.22c-.684-1.626-3.014-1.626-3.698 0L8.397 8.387l-4.552.361c-1.775.14-2.495 2.331-1.142 3.477l3.468 2.937-1.06 4.392c-.413 1.713 1.472 3.067 2.992 2.149L12 19.35l3.897 2.354c1.52.918 3.405-.436 2.992-2.15l-1.06-4.39 3.468-2.938c1.353-1.146.633-3.336-1.142-3.477l-4.552-.36-1.754-4.17Z"/></svg>
            </div>
            <span class="bg-brand-softer border border-brand-subtle text-fg-brand-strong text-xs font-medium px-1.5 py-0.5 rounded-sm">4.8 out of 5</span>
        </div>
       <Link to={`/produit/${p.reference}`}> 
    
            <h5 class="text-xl text-heading font-semibold tracking-tight">{p.nom}</h5>
        </Link>
        <div class="flex items-center justify-between mt-6">
            <span class="text-3xl font-extrabold text-heading text-green-600">{p.prix}€</span>
           <button type="button" onClick={()=>addProduct(p)}
           class=" pl-5 pr-5 pb-2 pt-2 bg-yellow-400 rounded-md hover:bg-yellow-700">Ajouter</button>
        </div>
    </div>
</div>

    </li>

  
)}

    </ul>
    </div>
)




}

export default ProduitComponent;