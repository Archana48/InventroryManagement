package com.organicsattva.exception;


public class SalesNotFoundException extends RuntimeException{
    public SalesNotFoundException(Long id){
        super("Could not found the user with id "+ id);
    }
}