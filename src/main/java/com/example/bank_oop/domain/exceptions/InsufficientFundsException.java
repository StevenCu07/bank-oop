package com.example.bank_oop.domain.exceptions;

public class InsufficientFundsException extends RuntimeException {
    public static final String DEFAULT_MESSAGE = "Saldo insuficiente para la operación";

    public static InsufficientFundsException withBalance(double balance, double amount) {
        return new InsufficientFundsException(
            String.format("Saldo insuficiente: balance actual %.2f, intento de retiro %.2f", balance, amount)
        );
    }

    public InsufficientFundsException() {
        super(DEFAULT_MESSAGE);
    }

    public InsufficientFundsException(String message) {
        super(message);
    }
}
