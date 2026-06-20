import { Link } from "react-router-dom"; 
import { logout } from "../../service/authService";

const UserDropdown = ({ open, setOpen }) => {
  if (!open) return null;

  return (
    <div  className="fixed inset-0 z-50" onClick={() => setOpen(false)}>
  
      <div className="fixed flex flex-col justify-center items-center w-64 h-48 right-28 top-24 mt-2 bg-gray-100 " onClick={(e) => e.stopPropagation()}>
      
      <Link to="/profile" className=" px-4 py-2 text-gray-800 hover:bg-gray-200">
          Mon Compte
        </Link>
        <Link to="/orders" className=" px-4 py-2 text-gray-800 hover:bg-gray-200">
          Mes Commandes
        </Link>
        <Link to="/setting" className=" px-4 py-2 text-gray-800 hover:bg-gray-200">
          Paramètres
        </Link>
        <button onClick={() => logout()}
        className="bg-black text-white rounded-xl mt-3 w-2/3 h-10 hover:bg-red-600">
         Déconnexion


        </button>
      
      
      
      
      </div>











    </div>
    
  ) 
};

export default UserDropdown;
