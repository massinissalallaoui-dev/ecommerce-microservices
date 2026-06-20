import { createAsyncThunk, createSlice } from "@reduxjs/toolkit";
import { getConnex } from "../../api/usersApi";
import { getToken } from "../../service/authService";
import { getUser } from "../../api/usersApi";
 const initialState={
    user:null,
    isConnected:!!getToken(),
    loading:false,
    error:null
    
 }
export const getConnexion=createAsyncThunk( 
    "connexion",
    async ({email,mdps})=>{
   const res= await getConnex(email,mdps);
    return res.data;
}
)
export const getUserByEmail=createAsyncThunk(
    "user/getme",
    async()=>{
        const res=await getUser(); 
        return res.data;  


    })



 export const ConnexionSlice=createSlice({
    name:"Connexion",
    initialState,
  extraReducers: (builder) => {
    builder
      .addCase(getConnexion.pending, (state) => {
        state.loading = true;
      })
      .addCase(getConnexion.fulfilled, (state, action) => {
        state.loading = false;
        state.isConnected = true;
      })
      .addCase(getConnexion.rejected, (state, action) => {
        state.loading = false;
        state.error = action.payload;
      })
      .addCase(getUserByEmail.pending, (state) => {
        state.loading = true;
      })
      .addCase(getUserByEmail.fulfilled, (state, action) => {
        state.loading = false;
        state.user = action.payload;
      })
      .addCase(getUserByEmail.rejected, (state, action) => {
        state.loading = false;
        state.error = action.payload});
      
      
      
      
      
  },
      }
    
 )
export default ConnexionSlice.reducer;