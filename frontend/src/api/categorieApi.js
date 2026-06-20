import api from "./axios";
export const getGat=()=>{
       return api.get("api/categories")
}