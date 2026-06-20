package com.ecommerce.utilisateur.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResetPasswordRequest {

    private String email;

    private String code;

    private String newPassword;

    private String confirmPassword;
}