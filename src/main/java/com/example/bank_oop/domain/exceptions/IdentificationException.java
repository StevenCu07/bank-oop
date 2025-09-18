package com.example.bank_oop.domain.exceptions;

public class IdentificationException extends RuntimeException {
    public static final String DEFAULT_MESSAGE = "Identificación inválida para la operación";

    public static IdentificationException forClient(long clientNumber) {
        return new IdentificationException("Identificación inválida para el cliente " + clientNumber);
    }

    public IdentificationException() {
        super(DEFAULT_MESSAGE);
    }

    public IdentificationException(String message) {
        super(message);
    }
}
