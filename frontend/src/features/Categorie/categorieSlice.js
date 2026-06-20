import { createAsyncThunk, createSlice } from "@reduxjs/toolkit";
import {getGat} from "../../api/categorieApi"
 const initialState={
    categorie:[],
    loading:true,
    error:null
    
 }
export const getAllGategorie=createAsyncThunk( 
    "Catgeorie",
    async ()=>{
   const res= await getGat();
   return res.data;
}
)



 export const GategorieSlice=createSlice({
    name:"Categorie",
    initialState,
  extraReducers: (builder) => {
    builder
      .addCase(getAllGategorie.pending, (state) => {
        state.loading = true;
      })
      .addCase(getAllGategorie.fulfilled, (state, action) => {
        state.loading = false;
          const data = action.payload;

  state.categorie = Array.isArray(data) ? data : [];
      })
      .addCase(getAllGategorie.rejected, (state, action) => {
        state.loading = false;
        state.error = action.payload;
      });
  },
      }
    
 )
export default GategorieSlice.reducer;