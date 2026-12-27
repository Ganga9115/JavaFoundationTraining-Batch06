package com.rental.model;

public class Customer {

    private int customerId;
    private String name;
    private String phoneNumber;

    public Customer(int customerId, String name, String phoneNumber) {

        if (customerId <= 0) {
            throw new IllegalArgumentException("Invalid customer ID");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Customer name required");
        }

        if (phoneNumber == null || !phoneNumber.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        this.customerId = customerId;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}