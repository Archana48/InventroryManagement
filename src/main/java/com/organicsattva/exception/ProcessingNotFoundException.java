package com.organicsattva.exception;


public class ProcessingNotFoundException extends RuntimeException{
    public ProcessingNotFoundException(Long id){
        super("Could not found the user with id "+ id);
    }
}