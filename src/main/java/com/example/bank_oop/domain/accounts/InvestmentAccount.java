package com.example.bank_oop.domain.accounts;

import com.example.bank_oop.domain.exceptions.InsufficientFundsException;
import com.example.bank_oop.domain.persons.Client;

public class InvestmentAccount extends Account {
    public static final double INITIAL_DEPOSIT = 25_000.0;
    public static final double MINIMUM_BALANCE = 10_000.0;

    public static double expectedReturn(double amount, double annualRate, int months) {
        double monthlyRate = annualRate / 12.0;
        return amount * Math.pow(1 + monthlyRate, months) - amount;
    }

    private boolean initialDepositMade;

    public InvestmentAccount(Client owner) {
        super(owner);
        this.initialDepositMade = false;
    }

    public boolean hasInitialDeposit() { return initialDepositMade; }

    @Override
    public void deposit(long userNumber, double amount) {
        ensureActive();
        verifyUser(userNumber);
        ensurePositiveAmount(amount);
        if (!initialDepositMade) {
            if (amount < INITIAL_DEPOSIT) {
                throw new IllegalArgumentException("El depósito inicial debe ser al menos de $25,000");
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

    @Override
    public double close(long userNumber, String identificationId) {
        initialDepositMade = false;
        return super.close(userNumber, identificationId);
    }
}
