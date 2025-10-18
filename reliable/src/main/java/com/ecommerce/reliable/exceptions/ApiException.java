package com.ecommerce.reliable.exceptions;

public class ApiException extends RuntimeException{
    private static final long serialVersionUid =1L;

    public ApiException() {
    }

    public ApiException(String message) {
        super(message);
    }
}
