import api from "./axios";
export const postForgotPassword=async(email)=>{
    return await api.post("auth/forgot-password", { email })
}
export const verifyResetCode=async({email,code})=>{
    return await api.post("auth/verify-reset-code", { email, code })
}
export const ResetPassword=async({email,code,newPassword,confirmPassword})=>{
    return await api.post("auth/reset-password", { email, code, newPassword, confirmPassword })
}