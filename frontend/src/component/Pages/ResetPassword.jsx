import { useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";

import { supprimerEmail } from "../../service/EmailService";
import api from "../../api/axios";

export default function ResetPassword() {
    const location = useLocation();
    const navigate = useNavigate();

    const email = location.state?.email;
    const code = location.state?.code;
    const [error, setError] = useState("");
    const [newPassword, setNewPassword] = useState("");
    const [confirmPassword, setConfirmPassword] = useState("");

    // sécurité si l'utilisateur arrive directement
    if (!email || !code) {
        navigate("/forgot-password");
        return null;
    }

    const handleSubmit = async (e) => {
        e.preventDefault();

        if (newPassword !== confirmPassword) {
            setError("le password et la confirmation ne correspondent pas");
            return;
        }

        try {
            // Exemple API
            await api.post("/auth/reset-password", {
                email,
                code,
                newPassword,
                confirmPassword
            });
           alert("Mot de passe réinitialisé avec succès !");
            supprimerEmail();
            navigate("/");
            
        } catch (error) {
            alert(error.message);
        }
    };

    return (
       <div className="max-w-md mx-auto mt-12 p-6 border border-gray-200 rounded-2xl shadow-md bg-white">
  <h2 className="text-2xl font-bold text-center text-gray-800 mb-4">
    Reset Password
  </h2>

  <p className="text-sm text-gray-600 mb-6">
    Email: <span className="font-medium">{email}</span>
  </p>
     {error && (
                    <p className="text-red-500 text-sm mb-4 text-center">
                        {error}
                    </p>
                )}
  <form onSubmit={handleSubmit} className="space-y-4">
    <div>
      <input
        type="password"
        placeholder="New Password"
        value={newPassword}
        onChange={(e) => setNewPassword(e.target.value)}
        required
        className="w-full px-4 py-3 border border-gray-300 rounded-xl focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent transition"
      />
    </div>

    <div>
      <input
        type="password"
        placeholder="Confirm Password"
        value={confirmPassword}
        onChange={(e) => setConfirmPassword(e.target.value)}
        required
        className="w-full px-4 py-3 border border-gray-300 rounded-xl focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent transition"
      />
    </div>

    <button
      type="submit"
      className="w-full bg-yellow-500 hover:bg-yellow-600 text-white font-semibold py-3 rounded-xl transition duration-200"
    >
      Reset Password
    </button>
  </form>
</div>
    );
}