import { createAsyncThunk, createSlice } from "@reduxjs/toolkit";
import {getAll} from "../../api/produitApi"
 const initialState={
    produit:[],
    loading:true,
    error:null
    
 }
export const getAllProduit=createAsyncThunk( 
    "Produit",
    async ()=>{
   const res= await getAll();
   return res.data;
}
)



 export const ProduitSlice=createSlice({
    name:"Produit",
    initialState,
  extraReducers: (builder) => {
    builder
      .addCase(getAllProduit.pending, (state) => {
        state.loading = true;
      })
      .addCase(getAllProduit.fulfilled, (state, action) => {
         state.loading = false;
  const payload = action.payload;
  
  // Si c'est un tableau → OK, sinon tableau vide
  state.produit = Array.isArray(payload) ? payload : [];
      })
      .addCase(getAllProduit.rejected, (state, action) => {
        state.loading = false;
        state.error = action.payload;
      });
  },
      }
    
 )
export default ProduitSlice.reducer;
