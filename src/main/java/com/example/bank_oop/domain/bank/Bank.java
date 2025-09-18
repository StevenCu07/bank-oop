package com.example.bank_oop.domain.bank;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.example.bank_oop.domain.accounts.Account;
import com.example.bank_oop.domain.accounts.InvestmentAccount;
import com.example.bank_oop.domain.accounts.SavingsAccount;
import com.example.bank_oop.domain.investments.InvestmentHouse;
import com.example.bank_oop.domain.investments.InvestmentOption;
import com.example.bank_oop.domain.persons.Client;
import com.example.bank_oop.domain.persons.Employee;

public class Bank {
    public static final int MAX_EMPLOYEES = 500;

    public static Bank named(String name) {
        return new Bank(name);
    }

    private final String name;
    private final Map<Long, Client> clientsByNumber;
    private final Map<Long, Employee> employeesByNumber;
    private final Map<Long, Account> accountsByNumber;
    private final Map<String, InvestmentHouse> housesByCode;

    public Bank(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El banco requiere un nombre");
        }
        this.name = name;
        this.clientsByNumber = new HashMap<>();
        this.employeesByNumber = new HashMap<>();
        this.accountsByNumber = new HashMap<>();
        this.housesByCode = new HashMap<>();
    }

    public String getName() { return name; }

    public void addClient(Client client) {
        Objects.requireNonNull(client, "El cliente no puede ser nulo");
        clientsByNumber.putIfAbsent(client.getNumber(), client);
    }

    public void hireEmployee(Employee employee) {
        Objects.requireNonNull(employee, "El empleado no puede ser nulo");
        if (employeesByNumber.size() >= MAX_EMPLOYEES) {
            throw new IllegalStateException("Se alcanzó el número máximo de empleados");
        }
        employeesByNumber.putIfAbsent(employee.getNumber(), employee);
    }

    public SavingsAccount openSavingsAccount(Client client, double annualInterestRate) {
        addClient(client);
        SavingsAccount account = new SavingsAccount(client, annualInterestRate);
        account.deposit(client.getNumber(), SavingsAccount.INITIAL_DEPOSIT);
        registerAccount(account);
        return account;
    }

    public InvestmentAccount openInvestmentAccount(Client client, double initialDeposit) {
        addClient(client);
        InvestmentAccount account = new InvestmentAccount(client);
        account.deposit(client.getNumber(), initialDeposit);
        registerAccount(account);
        return account;
    }

    public List<Client> getClients() {
        return Collections.unmodifiableList(new ArrayList<>(clientsByNumber.values()));
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(new ArrayList<>(employeesByNumber.values()));
    }

    public List<Account> getAccounts() {
        return Collections.unmodifiableList(new ArrayList<>(accountsByNumber.values()));
    }

    public List<Account> getAccountsForClient(long clientNumber) {
        List<Account> accounts = new ArrayList<>();
        for (Account account : accountsByNumber.values()) {
            if (account.getOwner().getNumber() == clientNumber) {
                accounts.add(account);
            }
        }
        return Collections.unmodifiableList(accounts);
    }

    public void deposit(long accountNumber, long clientNumber, double amount) {
        Account account = getAccountOrThrow(accountNumber);
        account.deposit(clientNumber, amount);
    }

    public void withdraw(long accountNumber, long clientNumber, String identificationId, double amount) {
        Account account = getAccountOrThrow(accountNumber);
        account.withdraw(clientNumber, identificationId, amount);
    }

    public double closeAccount(long accountNumber, long clientNumber, String identificationId) {
        Account account = getAccountOrThrow(accountNumber);
        double payout = account.close(clientNumber, identificationId);
        accountsByNumber.remove(accountNumber);
        return payout;
    }

    private void registerAccount(Account account) {
        accountsByNumber.put(account.getAccountNumber(), account);
    }

    private Account getAccountOrThrow(long accountNumber) {
        Account account = accountsByNumber.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("No existe una cuenta con número " + accountNumber);
        }
        return account;
    }

    public void registerInvestmentHouse(InvestmentHouse house) {
        Objects.requireNonNull(house, "La casa de inversión no puede ser nula");
        housesByCode.putIfAbsent(house.getCode(), house);
    }

    public InvestmentHouse getInvestmentHouse(String code) {
        return housesByCode.get(code);
    }

    public void offerInvestmentOption(String houseCode, InvestmentOption option) {
        InvestmentHouse house = housesByCode.get(houseCode);
        if (house == null) {
            throw new IllegalArgumentException("No existe una casa de inversión con código " + houseCode);
        }
        house.addOption(option);
    }

    public List<InvestmentHouse> getInvestmentHouses() {
        return Collections.unmodifiableList(new ArrayList<>(housesByCode.values()));
    }
}
