package com.rental.service;

import com.rental.model.Rental;

public class RentalPrinter {

    public void printRentalDetails(Rental rental, int lateDays,
                                   double totalAmount) {

        System.out.println("\n========== RENTAL DETAILS ==========");

        System.out.println("Rental ID: " + rental.getRentalId());

        System.out.println("Customer ID: " +
                rental.getCustomer().getCustomerId());

        System.out.println("Customer Name: " +
                rental.getCustomer().getName());

        System.out.println("Phone: " +
                rental.getCustomer().getPhoneNumber());

        System.out.println("Vehicle Type: " +
                rental.getVehicle().getVehicleType());

        System.out.println("Registration Number: " +
                rental.getVehicle().getRegistrationNumber());

        System.out.println("Rental Days: " + rental.getDays());

        System.out.println("Late Days: " + lateDays);

        System.out.println("Rental Amount: Rs. " +
                rental.calculateRentalAmount());

        System.out.println("Late Fee: Rs. " +
                rental.calculateLateFee(lateDays));

        System.out.println("Total Amount: Rs. " + totalAmount);

        System.out.println("====================================");
    }
}