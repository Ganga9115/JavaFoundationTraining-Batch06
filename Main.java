package com.rental.app;

import com.rental.model.*;
import com.rental.insurance.Insurable;
import com.rental.service.BillingService;
import com.rental.service.RentalPrinter;

public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer(
                101,
                "Ganga",
                "9876543210"
        );

        Vehicle car = new Car("TN01AB1234", 5);

        Rental rental = new Rental(
                1001,
                car,
                customer,
                5
        );

        int lateDays = 2;

        BillingService billingService = new BillingService();

        RentalPrinter printer = new RentalPrinter();

        double total = billingService.calculateTotal(
                rental,
                lateDays
        );

        printer.printRentalDetails(
                rental,
                lateDays,
                total
        );

        // Insurance demonstration

        System.out.println("\n========== INSURANCE ==========");

        if (car instanceof Insurable) {

            Insurable insurable = (Insurable) car;

            System.out.println("Insurance Amount: Rs. " +
                    insurable.calculateInsurance());
        }
    }
}