package com.example.bank_oop.domain.investments;

public class InvestmentOption {
    public static final int DEFAULT_TERM_MONTHS = 12;

    public static InvestmentOption simple(String code, RiskLevel riskLevel, double annualReturnRate, double minimumAmount, int termMonths) {
        return new InvestmentOption(code, riskLevel, annualReturnRate, minimumAmount, termMonths);
    }

    private final String code;
    private final RiskLevel riskLevel;
    private final double annualReturnRate;
    private final double minimumAmount;
    private final int termMonths;
    private InvestmentHouse house;

    public InvestmentOption(String code, RiskLevel riskLevel, double annualReturnRate, double minimumAmount, int termMonths) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("La opción de inversión requiere un código");
        }
        if (riskLevel == null) {
            throw new IllegalArgumentException("La opción de inversión requiere un nivel de riesgo");
        }
        if (annualReturnRate <= 0) {
            throw new IllegalArgumentException("La tasa anual debe ser positiva");
        }
        if (minimumAmount <= 0) {
            throw new IllegalArgumentException("El monto mínimo debe ser positivo");
        }
        if (termMonths <= 0) {
            throw new IllegalArgumentException("El plazo debe ser positivo");
        }
        this.code = code;
        this.riskLevel = riskLevel;
        this.annualReturnRate = annualReturnRate;
        this.minimumAmount = minimumAmount;
        this.termMonths = termMonths;
    }

    InvestmentOption assignHouse(InvestmentHouse house) {
        this.house = house;
        return this;
    }

    public String getCode() { return code; }
    public RiskLevel getRiskLevel() { return riskLevel; }
    public double getAnnualReturnRate() { return annualReturnRate; }
    public double getMinimumAmount() { return minimumAmount; }
    public int getTermMonths() { return termMonths; }
    public InvestmentHouse getHouse() { return house; }

    public boolean isAvailableForAmount(double amount) {
        return amount >= minimumAmount;
    }

    public double expectedReturn(double amount) {
        double monthlyRate = annualReturnRate / 12.0;
        return amount * Math.pow(1 + monthlyRate, termMonths) - amount;
    }
}
