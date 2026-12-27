package com.rental.model;

public class Rental {

    private int rentalId;
    private Vehicle vehicle;
    private Customer customer;
    private int days;

    public Rental(int rentalId, Vehicle vehicle,
                  Customer customer, int days) {

        if (rentalId <= 0) {
            throw new IllegalArgumentException("Invalid rental ID");
        }

        if (vehicle == null || customer == null) {
            throw new IllegalArgumentException("Vehicle and customer required");
        }

        if (days <= 0) {
            throw new IllegalArgumentException("Rental days must be positive");
        }

        this.rentalId = rentalId;
        this.vehicle = vehicle;
        this.customer = customer;
        this.days = days;
    }

    public int getRentalId() {
        return rentalId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDays() {
        return days;
    }

    public double calculateRentalAmount() {
        return vehicle.getVehicleType().getDailyRate() * days;
    }

    public double calculateLateFee(int lateDays) {

        if (lateDays < 0) {
            throw new IllegalArgumentException("Late days cannot be negative");
        }

        return vehicle.lateFee(lateDays);
    }
}