package com.rental.model;

import com.rental.insurance.Insurable;

public class Car extends Vehicle implements Insurable {

    private int seatingCapacity;

    public Car(String registrationNumber, int seatingCapacity) {
        super(registrationNumber, VehicleType.CAR);

        if (seatingCapacity <= 0) {
            throw new IllegalArgumentException("Invalid seating capacity");
        }

        this.seatingCapacity = seatingCapacity;
    }

    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    @Override
    public double lateFee(int days) {
        return days * 500;
    }

    @Override
    public double calculateInsurance() {
        return 1500;
    }
}