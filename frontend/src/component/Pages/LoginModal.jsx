import { useDispatch, useSelector } from "react-redux";
import { getConnexion } from "../../features/User/connexionSlice";
import { useState } from "react";
import { saveToken } from "../../service/authService";
import { Link, redirect, useNavigate } from "react-router-dom";
import { getUserByEmail } from "../../features/User/connexionSlice";
import { postForgotPassword } from "../../api/forgotPassword";
import { saveEmail } from "../../service/EmailService";
const LoginModal = ({ setOpenLogin }) => {
  const dispatch=useDispatch();
  const connexionState=useSelector((state)=>state.connexion);
  const[email,setEmail]=useState("");
  const[mdps,setMdps]=useState("");
  const[error,setError]=useState("");
  

  const navigate = useNavigate();

const forgotPassword = async () => {
  try {
    await postForgotPassword(email);
    saveEmail(email);
    setOpenLogin(false);
    navigate("/VerifyCode");
  } catch (err) {
    console.error(err);
  }
}; 
  const connexion=async (e)=>{
       
        e.preventDefault();


    try{
      const token = await dispatch(getConnexion({email,mdps})).unwrap();
     
      console.log("la reponse de connexion est ",token);
     
       
        saveToken(token);
        setOpenLogin(false);  
       dispatch(getUserByEmail(email));
    }catch(err){
      setError("Erreur de connexion. Vérifiez vos identifiants.");  
      console.error(err);

    }
  console.log("la connexion est ",connexionState.isConnected);
  console.log("user",connexionState.user);
  }
 

  return (
   
   <form onSubmit={connexion}>
   
    <div
      className="fixed inset-0 bg-black/50 flex items-center justify-center z-50"
      onClick={() => setOpenLogin(false)}
    >
   
      <div
        className="bg-white w-[380px] rounded-xl shadow-2xl p-6"
        onClick={(e) => e.stopPropagation()}
      > <h1 className="text-center text-yellow-500  text-4xl pb-24">

           EliteShop
                                 </h1>
           
        <h2 className="text-2xl text-black font-bold mb-5 text-center">Connexion</h2>
        {error && <p className="text-red-500 mb-4">{error}</p>}

        <input
          type="email"
          placeholder="Email"
          className="w-full mb-3 px-4 py-2 border rounded-lg text-black"
         onChange={(e)=>setEmail(e.target.value)}
        />

        <input
          type="password"
          placeholder="Mot de passe"
          className="w-full mb-4 px-4 py-2 border rounded-lg"
          onChange={(e)=>setMdps(e.target.value)}
        />
         <span onClick={()=>forgotPassword(email)} className="text-blue-600 cursor-pointer">
               Mot de passe oublié ?
           
            </span>


        <button type="submit" className="w-full bg-yellow-500 py-2 rounded-lg font-semibold hover:bg-yellow-600">
          Se connecter
        </button>

        <p className="text-sm text-black text-center mt-4">
       
    
          Pas de compte ?{"  "}
          
          <span className="text-blue-600 cursor-pointer">
             <Link to="/register">
            Créer un compte
            </Link>
            </span>
        </p>
      </div>
    </div>
    </form>
  );
};

export default LoginModal;
