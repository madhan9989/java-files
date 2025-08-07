package com.example.app;

public class ApiResponse {

    private boolean status;  // To store the status of the API response (success or failure)
    private String message;  // To store the message from the API (e.g., success or error message)

    // Getter and setter for status
    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    // Getter and setter for message
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
