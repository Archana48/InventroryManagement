package com.organicsattva.exception;


public class InventoryNotFoundException extends RuntimeException{
    public InventoryNotFoundException(Long id){
        super("Could not found the user with id "+ id);
    }

	public InventoryNotFoundException(String string) {
		  super("Could not found the user with id "+ string);
	}
}