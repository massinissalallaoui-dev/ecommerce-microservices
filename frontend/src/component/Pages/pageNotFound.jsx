 
import { Link } from "react-router-dom";
 export const PageNotFound=()=>{

 return( 
        <div className="min-h-screen flex flex-col justify-center">
        <div className="flex justify-center  text-red-600 text-7xl mb-4">Page not found</div>
        <div className="flex justify-center  text-gray-500 text-2x1">Sorry, we couldn’t find the page you’re looking for.</div>
        <div className="flex justify-center   m-6">
            
            <Link to="/" className="bg-blue-600 text-white  rounded-full  h-10 w-24 flex justify-center items-center   " >Retour</Link>
           <Link
        to="/"
        className="text-blue-600 hover:underline mb-4 inline-block ml-8 pt-2"
      >
        ← Nous Contacter
      </Link>
        </div>
   </div> )



 }