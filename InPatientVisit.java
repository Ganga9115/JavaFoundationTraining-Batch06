package com.hospital.model;

public class InPatientVisit extends Visit{
   private int numberOfDays;
   private double perDayCharge;

    public InPatientVisit(int visitId, VisitType visitType, double baseCharge, Patient patient, Doctor doctor, int numberOfDays, double perDayCharge) {
        super(visitId, visitType, baseCharge, patient, doctor);
        this.numberOfDays = numberOfDays;
        this.perDayCharge = perDayCharge;
    }

    public int getNumberOfDays() {
        return numberOfDays;
    }

    public void setNumberOfDays(int numberOfDays) {
        this.numberOfDays = numberOfDays;
    }

    public double getPerDayCharge() {
        return perDayCharge;
    }

    public void setPerDayCharge(double perDayCharge) {
        this.perDayCharge = perDayCharge;
    }
    // Bill = Base Charge + (Number of Days × Per Day Charge)
    @Override
    public double calculateBill()
    {
        return  getBaseCharge() + (numberOfDays * perDayCharge);
    }
}
