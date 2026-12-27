package com.rental.model;

public class Van extends Vehicle {

    private double loadCapacity;

    public Van(String registrationNumber, double loadCapacity) {
        super(registrationNumber, VehicleType.VAN);

        if (loadCapacity <= 0) {
            throw new IllegalArgumentException("Invalid load capacity");
        }

        this.loadCapacity = loadCapacity;
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    @Override
    public double lateFee(int days) {
        return days * 800;
    }
}