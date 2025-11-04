package com.example.springbootcarclasstask.exception.custom;

public class InvalidServiceTypeException extends RuntimeException {
    public InvalidServiceTypeException(String message) {
        super(message);
    }
}
