import { Navigate } from "react-router";
import { getToken } from "../../service/authService";


const ProtectedRoute=({children})=>{
    const token=getToken();

if(!token){
    return <Navigate to="/login" replace/>
}
return children;

}
export default ProtectedRoute;