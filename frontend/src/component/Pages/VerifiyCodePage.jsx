import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { verifyResetCode } from "../../api/forgotPassword";

const VerifyCodePage = () => {

    const navigate = useNavigate();

    
    const [code, setCode] = useState("");

    const [error, setError] = useState("");
    const [loading, setLoading] = useState(false);

    const handleVerify = async (e) => {

        e.preventDefault();
        const email = localStorage.getItem("email");

        setError("");
      
      
        if (!email || !code) {
            setError("Veuillez remplir tous les champs");
            return;
        }

        try {

            setLoading(true);

            await verifyResetCode({
                email,
                code
            });

            navigate("/reset-password", {
                state: {
                    email,
                    code
                }
            });

        } catch (err) {

            console.error(err);

            setError("Code invalide ou expiré");

        } finally {

            setLoading(false);
        }
    };

    return (

        <div className="min-h-screen flex items-center justify-center bg-gray-100">

            <div className="bg-white p-8 rounded-2xl shadow-xl w-[400px]">

                <h1 className="text-3xl font-bold text-center text-yellow-500 mb-8">
                    EliteShop
                </h1>

                <h2 className="text-2xl font-semibold text-center mb-6">
                    Vérification du code
                </h2>

                {error && (
                    <p className="text-red-500 text-sm mb-4 text-center">
                        {error}
                    </p>
                )}

                <form onSubmit={handleVerify}>

                    <input
                        type="text"
                        placeholder="Code à 6 chiffres"
                        className="w-full border px-4 py-3 rounded-lg mb-6 tracking-[10px] text-center text-2xl"
                        maxLength={6}
                        value={code}
                        onChange={(e) => setCode(e.target.value)}
                    />

                    <button
                        type="submit"
                        disabled={loading}
                        className="w-full bg-yellow-500 hover:bg-yellow-600 text-white py-3 rounded-lg font-semibold"
                    >
                        {
                            loading
                                ? "Vérification..."
                                : "Vérifier le code"
                        }
                    </button>

                </form>

            </div>

        </div>
    );
};

export default VerifyCodePage;