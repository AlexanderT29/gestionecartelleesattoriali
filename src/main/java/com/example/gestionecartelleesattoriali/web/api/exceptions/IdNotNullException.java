package com.example.gestionecartelleesattoriali.web.api.exceptions;

public class IdNotNullException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public IdNotNullException(String message) {
        super(message);
    }

}
