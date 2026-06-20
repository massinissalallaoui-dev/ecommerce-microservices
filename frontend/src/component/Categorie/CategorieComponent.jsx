
import { useParams } from "react-router";
import { Link } from "react-router-dom";
import { useEffect } from "react"
import { useDispatch, useSelector } from "react-redux"

import { getAllGategorie } from "../../features/Categorie/categorieSlice";
import { PageNotFound } from "../Pages/pageNotFound";
import { Loader } from "../../loader/loader";
 


 export default function CategorieComponent(){
 const dispatch=useDispatch();
    useEffect(() => {
    dispatch(getAllGategorie());
  }, [dispatch]);


    const {id} =useParams();
    const categorie =useSelector(state=>state.categorie.categorie.find((c)=>c.id===Number(id)));
    const loading=useSelector(state=>state.categorie.loading);
 if(loading){
    return (<Loader/>)
 }
 
 
    if(!categorie){
    return( 
    <PageNotFound/>
    
        )
  }

return(

 <div>
   <div className=" bg-black "  >
       
 <div className="  text-white   flex justify-center items-center text-4xl  pb-7  "> {categorie.nomdecategorie}</div>
</div>


<ul id="Cards" >
    {categorie.produits.map((p)=>
    <li>
      

<div id="Card"
class="w-full max-w-sm bg-neutral-primary-soft p-6 border border-default rounded-base shadow-xs">
   <Link to={`/produit/${p.reference}`}>
    
        <img class="rounded-base mb-6" src="data:image/jpeg;base64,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" alt="product image" />
    </Link>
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
            <span class="text-3xl font-extrabold text-heading">{p.prix}£</span>
           <button type="button" class="text-white bg-gradient-to-r from-blue-500 via-blue-600 to-blue-700 hover:bg-gradient-to-br focus:ring-4 focus:outline-none focus:ring-blue-300 dark:focus:ring-blue-800 shadow-lg shadow-blue-500/50 dark:shadow-lg
            dark:shadow-blue-800/80 font-medium rounded-base text-sm px-4 py-2.5 text-center leading-5">Ajouter</button>
        </div>
    </div>
</div>

    </li>

  
)}

    </ul>






 </div>



    
)
 }