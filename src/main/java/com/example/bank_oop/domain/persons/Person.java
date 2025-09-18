package com.example.bank_oop.domain.persons;

public abstract class Person {
    protected final long number;
    protected String name;

    protected static long nextNumber = 1;
    public static long nextSequentialNumber() { return nextNumber++; }

    protected Person(long number, String name) {
        this.number = number;
        this.name = name;
    }

    public long getNumber() { return number; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
