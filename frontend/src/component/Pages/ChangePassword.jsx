import { useEffect, useState } from "react";
import { updatePassword } from "../../api/usersApi";
import { logout } from "../../service/authService";

const ChangePassword = ({ id,onClose
 }) => {
    const [message,setmessage]=useState("");
    const [mdps,setMdps]=useState({Amdps:"",Nmdps:""});
    const handleChange=(e)=>{const {name,value}=e.target;
    setMdps((prevData)=>({...prevData,[name]:value}));}
    

  const handleUpdatePassword=async (e)=>{
  e.preventDefault();
  try{
    await updatePassword(id,mdps.Amdps,mdps.Nmdps);
    console.log("Mot de passe modifié avec succès. Veuillez vous reconnecter avec votre nouveau mot de passe.");
    setmessage("Mot de passe modifié avec succès. Veuillez vous reconnecter avec votre nouveau mot de passe.");
    onClose();
    logout();
    
  }
  catch(err){console.error(err);
  setmessage("Erreur lors de la modification du mot de passe. Veuillez réessayer.");
  }} 




  return (
   
   <form >
   
    <div
      className="fixed inset-0 bg-black/50 flex items-center justify-center z-50"
      onClick={onClose}
    >
   
      <div
        className="bg-white w-[380px] rounded-xl shadow-2xl p-6"
        onClick={(e) => e.stopPropagation()}
      > <h1 className="text-center text-black text-3xl pb-24">

           Changement de mot de passe
                                 </h1>
           

       

        <input
          type="password"
          placeholder="ancien mot de passe"
          className="w-full mb-3 px-4 py-2 border rounded-lg text-black"
          name="Amdps"
          onChange={handleChange}
        />

        <input
          type="password"
          placeholder="Nouveau mot de passe"
          className="w-full mb-4 px-4 py-2 border rounded-lg"
          name="Nmdps"
          onChange={handleChange}
        />

        <button type="submit" className="w-full bg-yellow-500 py-2 rounded-lg font-semibold hover:bg-yellow-600"
         onClick={handleUpdatePassword}>
          Modifier le mot de passe
        </button>
        {message && <p className="text-center mt-4 text-yellow-600">{message}</p>}
       
      </div>
    </div>
    </form>
  );
 };

export default ChangePassword;
