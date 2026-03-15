package com.devsenior.svacca.httpcodes.exception;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(){
        super("El usuario no ha sido encontrado en el sistema");
    }

    public UserNotFoundException(String message){
        super(message);
    }
} 
