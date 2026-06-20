package com.ecommerce.utilisateur.exception;

public class EmailDejaExsistantException extends RuntimeException{
    public EmailDejaExsistantException(String message){
            super(message);
            
    }
}
