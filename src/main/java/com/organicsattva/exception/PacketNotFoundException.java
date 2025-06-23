package com.organicsattva.exception;


public class PacketNotFoundException extends RuntimeException{
    public PacketNotFoundException(Long id){
        super("Could not found the user with id "+ id);
    }
}