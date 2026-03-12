package com.example.userRegistration.exception;

public class BadRequestException extends RuntimeException {

    public BadRequestException(String message){
        super(message);
    }

}
