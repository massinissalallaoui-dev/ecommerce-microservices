
import { useEffect ,useState } from "react";
import { useDispatch } from "react-redux";
import { getUserByEmail } from "../../features/User/connexionSlice";
import { useSelector } from "react-redux";
import { updateUser } from "../../api/usersApi";
import { logout } from "../../service/authService";
import { Navigate } from "react-router";
import ChangePassword from "./ChangePassword";
import { useNavigate } from "react-router-dom";
export const Setting = () => {
const dispatch = useDispatch();
const user = useSelector((state) => state.connexion.user);
const [userData, setUserData] =useState({nom:"",email:""}); 
const [changePassword, setChangePassword] = useState(false);
const navigate=useNavigate();

  
useEffect(() => {
dispatch(getUserByEmail());
}, [dispatch]);
useEffect(() => {
  if (user) {
    setUserData({
      nom: user.nom,
      email: user.email,
    
    });
  }
}, [user]);
const handleInputChange = (e) => {const { name, value } = e.target; 

setUserData((prevData) => ({ ...prevData, [name]: value })); }

const handleUpdateUser = async (e) => {
  e.preventDefault();
  try{
 await updateUser(user.id, userData.nom, userData.email);
 console.log("User Modier je vous invite à vous reconnecter pour voir les changements");
  navigate("/");
 logout();

  }catch(err){console.error(err); } }






  return (
 <div className="min-h-screen bg-gradient-to-br from-black to-gray-200 flex items-center justify-center p-6">
  <div className="bg-white shadow-2xl rounded-3xl w-full max-w-md p-8 transition-all duration-300 hover:shadow-xl">
    
    <h1 className="text-3xl font-bold text-center text-gray-800 mb-6">
      Account Settings
    </h1>

    {user && (
      
      <div className="space-y-4">
        
        
        <div className="flex justify-center">
          <div className="w-24 h-24 rounded-full bg-gradient-to-r from-zinc-950 to-neutral-700 flex items-center justify-center text-yellow-500 text-3xl font-bold shadow-lg">
            {user.nom?.charAt(0).toUpperCase()}
          </div>
        </div>

        
        <div className="bg-gray-50 rounded-xl p-4 shadow-inner">
          <p className="text-sm text-gray-500">User ID</p>
          <input type="text"  value={user.id} readOnly className="bg-transparent border-none outline-none w-full p-4" />
        </div>

        <div className="bg-gray-50 rounded-xl p-4 shadow-inner">
          <p className="text-sm text-gray-500">Full Name</p>
          <input className="w-full rounded-xl p-4 shadow-inner"type="text" name="nom" value={userData.nom}  onChange={handleInputChange}  />    
        </div>

        <div className="bg-gray-50 rounded-xl p-4 shadow-inner">
          <p className="text-sm text-gray-500">Email Address</p>
          <input className="w-full rounded-xl p-4 shadow-inner" type="text" name="email" value={userData.email} onChange={handleInputChange} />
        </div>
        <div>
         <div className="bg-gray-50 rounded-xl p-4 shadow-inner">
          <p className="text-sm text-gray-500">Password</p>
          <input className="w-full rounded-xl p-4 shadow-inner" type="password" name="motDePasse" value="MotdePasse" onChange={handleInputChange} />
        </div>
          <p className="text-sm text-gray-500 mt-2">Note: For security reasons, you cannot change your password here. Please use the <span className="cursor-pointer text-blue-500 hover:underline"
          
          onClick={()=>setChangePassword(true)}>Forgot Password</span> option on the login page to reset it.</p>

        </div>  
        {changePassword && <ChangePassword  id={user.id}  onClose={()=>setChangePassword(false) }/>}
        <button className="w-full mt-6 bg-yellow-500  hover:bg-yellow-600 text-white py-3 rounded-xl font-semibold transition duration-300" onClick={handleUpdateUser}>
          Modifier le Profile
        </button>

      </div>
    )}

  </div>
</div>

  );
}





