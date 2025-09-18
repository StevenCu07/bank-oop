package com.example.bank_oop.domain.persons;

public class Employee extends Person {
    private String position;
    private double salary;
    private int years;

    public static final int BASE_VACATION_DAYS = 5;
    public static final int INCREMENT_PER_YEAR = 2;
    public static final int MAX_VACATION_DAYS = 20;

    public static int calculateVacationDays(int years) {
        if (years <= 0) return 0;
        int days = BASE_VACATION_DAYS + (years - 1) * INCREMENT_PER_YEAR;
        return Math.min(days, MAX_VACATION_DAYS);
    }

    public Employee(String name, String position, double salary, int years) {
        super(Person.nextSequentialNumber(), name);
        this.position = position;
        this.salary = salary;
        this.years = years;
    }

    public String getPosition() { return position; }
    public double getSalary() { return salary; }
    public int getYears() { return years; }
    public int getVacationDays() { return calculateVacationDays(years); }
}
