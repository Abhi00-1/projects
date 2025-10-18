package com.ecommerce.reliable.payload;

public class ApiResponse {
    public String message;
    private boolean status;

    public ApiResponse(String message, boolean status) {
        this.message = message;
        this.status = status;
    }
}
