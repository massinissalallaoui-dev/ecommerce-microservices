import { BrowserRouter, Routes, Route } from "react-router-dom";
import './App.css';

import ProduitComponent from './component/Produit/ProduitComponent';
import ProduitDetail from './component/Produit/ProduitDetail';
import CategorieComponent from './component/Categorie/CategorieComponent';
import { SignIn } from './component/User/Compte/SignIn';
import { Setting } from './component/Pages/Setting';
import { Navbar } from "./component/Navbar/Navbar";
import ResetPassword from "./component/Pages/ResetPassword";



import useCart from "./service/hooks/useCart";
import { Panier } from "./component/Pages/panier";
import ProtectedRoute from "./component/ProtectedRoute/ProtectedRoute";
import PaymentPage from "./component/Paiment/Paiment";
import MesCommandes from "./component/Commande/Commande";
import VerifyCodePage from "./component/Pages/VerifiyCodePage";

function App() {

  const { cart, addProduct, removeProduct ,clearCart } = useCart();

  return (
    <BrowserRouter>

      <Navbar cart={cart} />

      <Routes>
        <Route 
          path="/" 
          element={<ProduitComponent addProduct={addProduct} clearCart={clearCart} />} 
        />

        <Route 
          path="/produit/:reference" 
          element={<ProduitDetail addProduct={addProduct} />} 
        />

        <Route 
          path="/categorie/:id" 
          element={<CategorieComponent addProduct={addProduct} />} 
        />

        <Route path="/register" element={<SignIn />} />

        <Route path="/setting" element={
          <ProtectedRoute><Setting />
          </ProtectedRoute>
          
          } />
            <Route path="/Panier" 
            element={<Panier cart={cart} removeProduct={removeProduct} clearCart={clearCart} />} />

             <Route 
          path="/paiment/:id" 
        element={<PaymentPage />} />
          <Route 
          path="/commande" 
        element={<MesCommandes/>} />
         <Route 
          path="/VerifyCode" 
        element={<VerifyCodePage/>} />
        
         <Route 
          path="/reset-password" 
        element={<ResetPassword/>} />
      </Routes>
      
    </BrowserRouter>
  );
}

export default App;
