package com.organicsattva.exception;

public class VendorNotFoundException extends RuntimeException{

    public VendorNotFoundException(Long id){
        super("Could not found the user with id "+id);
    }

}
