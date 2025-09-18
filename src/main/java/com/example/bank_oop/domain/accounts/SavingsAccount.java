package com.example.bank_oop.domain.accounts;

import com.example.bank_oop.domain.exceptions.InsufficientFundsException;
import com.example.bank_oop.domain.persons.Client;

public class SavingsAccount extends Account {
    public static final double INITIAL_DEPOSIT = 1_000.0;
    public static final double MINIMUM_BALANCE = 500.0;

    public static double monthlyRateFromAnnual(double annualRate) {
        return annualRate / 12.0;
    }

    private final double annualInterestRate;
    private boolean initialDepositMade;

    public SavingsAccount(Client owner, double annualInterestRate) {
        super(owner);
        if (annualInterestRate < 0) {
            throw new IllegalArgumentException("La tasa anual no puede ser negativa");
        }
        this.annualInterestRate = annualInterestRate;
        this.initialDepositMade = false;
    }

    public double getAnnualInterestRate() { return annualInterestRate; }
    public boolean hasInitialDeposit() { return initialDepositMade; }

    @Override
    public void deposit(long userNumber, double amount) {
        ensureActive();
        verifyUser(userNumber);
        ensurePositiveAmount(amount);
        if (!initialDepositMade) {
            if (Double.compare(amount, INITIAL_DEPOSIT) != 0) {
                throw new IllegalArgumentException("El primer depósito debe ser exactamente de $1,000");
            }
            initialDepositMade = true;
        }
        credit(amount);
    }

    @Override
    public void withdraw(long userNumber, String identificationId, double amount) {
        ensureActive();
        verifyUser(userNumber);
        verifyIdentification(identificationId);
        ensurePositiveAmount(amount);
        if (!initialDepositMade) {
            throw new IllegalStateException("No se pueden realizar retiros antes del depósito inicial");
        }
        if (balance - amount < MINIMUM_BALANCE) {
            throw new InsufficientFundsException(
                String.format("El retiro deja la cuenta por debajo del mínimo permitido de %.2f", MINIMUM_BALANCE)
            );
        }
        debit(amount);
    }

    public double applyMonthlyInterest() {
        ensureActive();
        if (!initialDepositMade) {
            return 0.0;
        }
        double monthlyInterest = balance * monthlyRateFromAnnual(annualInterestRate);
        credit(monthlyInterest);
        return monthlyInterest;
    }
}
