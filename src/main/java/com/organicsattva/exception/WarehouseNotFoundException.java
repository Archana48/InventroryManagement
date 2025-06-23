package com.organicsattva.exception;


public class WarehouseNotFoundException extends RuntimeException{
    public WarehouseNotFoundException(Long id){
        super("Could not found the user with id "+ id);
    }
}