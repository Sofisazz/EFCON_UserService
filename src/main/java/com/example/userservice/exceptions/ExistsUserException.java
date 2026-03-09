package com.example.userservice.exceptions;

public class ExistsUserException extends RuntimeException {
    private String type;

    public ExistsUserException(String message, String type) {
        super(message);
        this.type = type;
    }

    public String getType() {
        return type;
    }

}
