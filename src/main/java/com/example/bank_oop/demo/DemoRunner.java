package com.example.bank_oop.demo;

import java.util.Arrays;
import java.util.List;

import com.example.bank_oop.domain.accounts.Account;
import com.example.bank_oop.domain.accounts.InvestmentAccount;
import com.example.bank_oop.domain.accounts.SavingsAccount;
import com.example.bank_oop.domain.bank.Bank;
import com.example.bank_oop.domain.investments.InvestmentHouse;
import com.example.bank_oop.domain.investments.InvestmentOption;
import com.example.bank_oop.domain.investments.RiskLevel;
import com.example.bank_oop.domain.persons.Client;
import com.example.bank_oop.domain.persons.Employee;

public class DemoRunner {
    public static void main(String[] args) {
        new DemoRunner().run();
    }

    public void run() {
        Bank bank = Bank.named("Banco Sena");

        System.out.println("=== DEMO BANCO SENA ===\n");
        setupEmployees(bank);

        Client ana = new Client("Ana Lopez", Client.ID_PREFIX + "0001A");
        Client luis = new Client("Luis Diaz", Client.ID_PREFIX + "0002B");

        System.out.println("-- Creación de cuentas de clientes");
        SavingsAccount anaSavings = bank.openSavingsAccount(ana, 0.05);
        InvestmentAccount anaInvestment = bank.openInvestmentAccount(ana, 30_000.0);
        InvestmentAccount luisInvestment = bank.openInvestmentAccount(luis, InvestmentAccount.INITIAL_DEPOSIT);
        printAccounts(bank.getAccounts());

        System.out.println("\n-- Operaciones sobre cuenta de ahorros (polimorfismo sobre Account)");
        performSavingsOperations(bank, anaSavings, ana);

        System.out.println("\n-- Operaciones sobre cuenta de inversión");
        performInvestmentOperations(bank, anaInvestment, ana);

        System.out.println("\n-- Opciones de inversión externas");
        demonstrateInvestmentOptions(bank);

        System.out.println("\n-- Cierre de una cuenta de inversión");
        double closingAmount = bank.closeAccount(luisInvestment.getAccountNumber(), luis.getNumber(), luis.getIdentificationId());
        System.out.printf("Luis recibe %.2f al cerrar su inversión.%n", closingAmount);

        System.out.println("\n=== FIN DE LA DEMO ===");
    }

    private void setupEmployees(Bank bank) {
        Employee teller = new Employee("Carlos Perez", "Cajero", 1_200.0, 3);
        Employee supervisor = new Employee("Mariana Soto", "Supervisora", 2_200.0, 7);
        bank.hireEmployee(teller);
        bank.hireEmployee(supervisor);

        System.out.println("-- Plantilla de empleados");
        for (Employee employee : bank.getEmployees()) {
            System.out.printf("Empleado %s (#%d) puesto=%s salario=%.2f vacaciones=%d días%n",
                employee.getName(), employee.getNumber(), employee.getPosition(), employee.getSalary(), employee.getVacationDays());
        }
        System.out.println();
    }

    private void performSavingsOperations(Bank bank, SavingsAccount account, Client owner) {
        double extraDeposit = 500.0;
        bank.deposit(account.getAccountNumber(), owner.getNumber(), extraDeposit);
        System.out.printf("Depósito adicional de %.2f, nuevo saldo: %.2f%n", extraDeposit, account.getBalance());

        double interest = account.applyMonthlyInterest();
        System.out.printf("Interés mensual calculado (tasa anual %.2f%%): %.2f, saldo final: %.2f%n",
            account.getAnnualInterestRate() * 100, interest, account.getBalance());

        double withdrawal = 400.0;
        bank.withdraw(account.getAccountNumber(), owner.getNumber(), owner.getIdentificationId(), withdrawal);
        System.out.printf("Retiro de %.2f, saldo restante: %.2f%n", withdrawal, account.getBalance());
    }

    private void performInvestmentOperations(Bank bank, InvestmentAccount account, Client owner) {
        double withdrawal = 5_000.0;
        bank.withdraw(account.getAccountNumber(), owner.getNumber(), owner.getIdentificationId(), withdrawal);
        System.out.printf("Retiro autorizado de %.2f, saldo restante: %.2f%n", withdrawal, account.getBalance());

        double topUp = 12_000.0;
        bank.deposit(account.getAccountNumber(), owner.getNumber(), topUp);
        System.out.printf("Nuevo depósito de %.2f, saldo actual: %.2f%n", topUp, account.getBalance());
    }

    private void demonstrateInvestmentOptions(Bank bank) {
        InvestmentHouse house = InvestmentHouse.trusted("INV-001", "Inversiones Seguras");
        bank.registerInvestmentHouse(house);

        List<InvestmentOption> options = Arrays.asList(
            InvestmentOption.simple("CONS-12", RiskLevel.LOW, 0.045, 5_000.0, 12),
            InvestmentOption.simple("BAL-24", RiskLevel.MEDIUM, 0.065, 8_000.0, 24),
            InvestmentOption.simple("AGG-36", RiskLevel.HIGH, 0.10, 15_000.0, 36)
        );

        for (InvestmentOption option : options) {
            bank.offerInvestmentOption(house.getCode(), option);
            double sampleAmount = Math.max(option.getMinimumAmount(), 10_000.0);
            double expected = option.expectedReturn(sampleAmount);
            System.out.printf("Opción %s (%s) plazo=%d meses, inversión %.2f -> retorno esperado %.2f%n",
                option.getCode(), option.getRiskLevel(), option.getTermMonths(), sampleAmount, expected);
        }
    }

    private void printAccounts(List<Account> accounts) {
        for (Account account : accounts) {
            System.out.printf("Cuenta %s #%d titular=%s saldo=%.2f%n",
                account.getClass().getSimpleName(), account.getAccountNumber(), account.getOwner().getName(), account.getBalance());
        }
    }
}
