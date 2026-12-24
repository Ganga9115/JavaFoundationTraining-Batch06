package com.hospital.model;

public class EmergencyVisit extends Visit{
   private double emergencySurcharge;

    public EmergencyVisit(int visitId, VisitType visitType, double baseCharge, Patient patient, Doctor doctor, double emergencySurcharge) {
        super(visitId, visitType, baseCharge, patient, doctor);
        this.emergencySurcharge = emergencySurcharge;
    }

    public double getEmergencySurcharge() {
        return emergencySurcharge;
    }

    public void setEmergencySurcharge(double emergencySurcharge) {
        this.emergencySurcharge = emergencySurcharge;
    }
    @Override
    public double calculateBill()
    {
        return getBaseCharge() + emergencySurcharge;
    }
}
