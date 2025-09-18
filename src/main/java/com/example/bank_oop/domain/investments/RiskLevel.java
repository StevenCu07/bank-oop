package com.example.bank_oop.domain.investments;

public enum RiskLevel {
    LOW(0.03),
    MEDIUM(0.06),
    HIGH(0.10);

    public static final double MAX_SUGGESTED_RETURN = 0.15;

    public static RiskLevel fromScore(double score) {
        if (score < 0.33) {
            return LOW;
        }
        if (score < 0.66) {
            return MEDIUM;
        }
        return HIGH;
    }

    private final double suggestedAnnualReturn;

    RiskLevel(double suggestedAnnualReturn) {
        this.suggestedAnnualReturn = suggestedAnnualReturn;
    }

    public double getSuggestedAnnualReturn() {
        return suggestedAnnualReturn;
    }
}
