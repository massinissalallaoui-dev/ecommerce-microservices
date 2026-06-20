
export const saveEmail=(email)=>{
    localStorage.setItem("email",email)
}
export const getEmail=()=>{
    return localStorage.getItem("email");
}
export const supprimerEmail=()=>{
    localStorage.removeItem("email");
  
    };