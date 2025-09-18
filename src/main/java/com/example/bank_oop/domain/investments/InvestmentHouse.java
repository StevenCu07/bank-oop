package com.example.bank_oop.domain.investments;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InvestmentHouse {
    public static final double MAX_RELIABILITY = 100.0;

    public static InvestmentHouse trusted(String code, String name) {
        return new InvestmentHouse(code, name, MAX_RELIABILITY * 0.8);
    }

    private final String code;
    private final String name;
    private double reliabilityScore;
    private final List<InvestmentOption> options;

    public InvestmentHouse(String code, String name, double reliabilityScore) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("La casa de inversión requiere un código");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("La casa de inversión requiere un nombre");
        }
        if (reliabilityScore < 0 || reliabilityScore > MAX_RELIABILITY) {
            throw new IllegalArgumentException("El puntaje de confiabilidad debe estar entre 0 y 100");
        }
        this.code = code;
        this.name = name;
        this.reliabilityScore = reliabilityScore;
        this.options = new ArrayList<>();
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public double getReliabilityScore() { return reliabilityScore; }

    public void setReliabilityScore(double reliabilityScore) {
        if (reliabilityScore < 0 || reliabilityScore > MAX_RELIABILITY) {
            throw new IllegalArgumentException("El puntaje de confiabilidad debe estar entre 0 y 100");
        }
        this.reliabilityScore = reliabilityScore;
    }

    public List<InvestmentOption> getOptions() {
        return Collections.unmodifiableList(options);
    }

    public void addOption(InvestmentOption option) {
        if (option == null) {
            throw new IllegalArgumentException("No se puede registrar una opción nula");
        }
        if (option.getHouse() != null && option.getHouse() != this) {
            throw new IllegalArgumentException("La opción ya pertenece a otra casa de inversión");
        }
        options.add(option.assignHouse(this));
    }
}
