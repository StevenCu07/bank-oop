package com.example.bank_oop.domain.accounts;

import com.example.bank_oop.domain.exceptions.IdentificationException;
import com.example.bank_oop.domain.exceptions.InsufficientFundsException;
import com.example.bank_oop.domain.persons.Client;

public abstract class Account {
    protected final long accountNumber;
    protected final Client owner;
    protected double balance;
    protected boolean active;

    protected static long nextAccountNumber = 10_000;
    public static long nextSequentialAccountNumber() { return nextAccountNumber++; }

    protected Account(Client owner) {
        this(owner, 0.0);
    }

    protected Account(Client owner, double startingBalance) {
        if (owner == null) {
            throw new IllegalArgumentException("La cuenta requiere un cliente válido");
        }
        if (startingBalance < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }
        this.owner = owner;
        this.accountNumber = Account.nextSequentialAccountNumber();
        this.balance = startingBalance;
        this.active = true;
    }

    public long getAccountNumber() { return accountNumber; }
    public Client getOwner() { return owner; }
    public double getBalance() { return balance; }
    public boolean isActive() { return active; }

    protected void ensureActive() {
        if (!active) {
            throw new IllegalStateException("La cuenta está cerrada");
        }
    }

    protected void ensurePositiveAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("El monto debe ser positivo");
        }
    }

    protected void verifyUser(long userNumber) {
        if (owner.getNumber() != userNumber) {
            throw IdentificationException.forClient(userNumber);
        }
    }

    protected void verifyIdentification(String identificationId) {
        if (identificationId == null || !identificationId.equals(owner.getIdentificationId())) {
            throw new IdentificationException("Identificación no válida para el titular de la cuenta");
        }
    }

    protected void credit(double amount) {
        balance += amount;
    }

    protected void debit(double amount) {
        if (balance < amount) {
            throw InsufficientFundsException.withBalance(balance, amount);
        }
        balance -= amount;
    }

    public abstract void deposit(long userNumber, double amount);
    public abstract void withdraw(long userNumber, String identificationId, double amount);

    public double close(long userNumber, String identificationId) {
        ensureActive();
        verifyUser(userNumber);
        verifyIdentification(identificationId);
        double payout = balance;
        balance = 0;
        active = false;
        return payout;
    }

    @Override
    public String toString() {
        return String.format("%s #%d saldo=%.2f", getClass().getSimpleName(), accountNumber, balance);
    }
}
