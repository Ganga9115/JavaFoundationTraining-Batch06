package com.rental.model;

import com.rental.insurance.Insurable;

public class Bike extends Vehicle implements Insurable {

    private int engineCapacity;

    public Bike(String registrationNumber, int engineCapacity) {
        super(registrationNumber, VehicleType.BIKE);

        if (engineCapacity <= 0) {
            throw new IllegalArgumentException("Invalid engine capacity");
        }

        this.engineCapacity = engineCapacity;
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    @Override
    public double lateFee(int days) {
        return days * 200;
    }

    @Override
    public double calculateInsurance() {
        return 500;
    }
}