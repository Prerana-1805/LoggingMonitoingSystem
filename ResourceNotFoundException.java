package com.example.loggingdemo.exception;

public class ResourceNotFoundException extends RuntimeException {
    
    // Explicit serial version identifier to resolve the exception serialization warning/error
    private static final long serialVersionUID = 1L;

    public ResourceNotFoundException(String message) {
        super(message);
    }
}