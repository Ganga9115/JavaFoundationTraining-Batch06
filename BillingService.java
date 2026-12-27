package com.rental.service;

import com.rental.model.Rental;

public class BillingService {

    public double calculateTotal(Rental rental, int lateDays) {

        double rentalAmount = rental.calculateRentalAmount();

        double lateFee = rental.calculateLateFee(lateDays);

        return rentalAmount + lateFee;
    }
}