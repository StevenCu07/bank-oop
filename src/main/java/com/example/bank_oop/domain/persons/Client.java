package com.example.bank_oop.domain.persons;

public class Client extends Person {
    private String identificationId;

    public static final String ID_PREFIX = "CLI-";
    public static boolean isIdentificationValid(String id) {
        return id != null && id.matches("[A-Za-z0-9\\-]{5,}");
    }

    public Client(String name, String identificationId) {
        super(Person.nextSequentialNumber(), name);
        this.identificationId = identificationId;
    }

    public String getIdentificationId() { return identificationId; }
    public void setIdentificationId(String identificationId) { this.identificationId = identificationId; }
}
