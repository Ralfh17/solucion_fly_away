package com.example.flyawaytravelsolution.exception;

public class DuplicateFlightNumberException extends RuntimeException {

    public DuplicateFlightNumberException(String message) {
        super(message);
    }
}