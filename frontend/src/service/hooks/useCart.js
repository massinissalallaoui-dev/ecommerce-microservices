import { useState, useEffect } from "react";

const KEY = "cart";

export default function useCart() {

  const [cart, setCart] = useState(() => {
    const savedCart = localStorage.getItem(KEY);
    return savedCart ? JSON.parse(savedCart) : [];
  });

 
  useEffect(() => {
    localStorage.setItem(KEY, JSON.stringify(cart));
  }, [cart]);


const addProduct = (product) => {
  setCart((prev) => {
    const existingProduct = prev.find(
      (item) => item.reference === product.reference
    );

    if (existingProduct) {
     
      return prev.map((item) =>
        item.reference === product.reference
          ? { ...item, qtt: item.qtt + 1 }
          : item
      );
    } else {
     
      return [...prev, { ...product, qtt: 1 }];
    }
  });
};

  
  const removeProduct = (reference) => {
    setCart((prev)=>{
   const produit =prev.find((item)=>item.reference===reference)
   if (!produit) return prev; 
   if(produit.qtt<=1){
    return prev.filter((p)=>p.reference !== reference)

   }
   else{
    return prev.map((p)=>
    p.reference===reference
  ? { ...p,qtt:p.qtt - 1}:p)
   }})
  };

  
  const clearCart = () => {
    setCart([]);
  };

  return {
    cart,
    addProduct,
    removeProduct,
    clearCart
  };
}
