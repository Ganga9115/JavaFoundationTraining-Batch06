package com.hospital.model;

public abstract class  Visit {
   private int visitId;
    private final VisitType visitType;
    private double baseCharge;
    private Patient patient;
    private Doctor doctor;
    public Visit(int visitId, VisitType visitType, double baseCharge, Patient patient, Doctor doctor) {
        this.visitId = visitId;
        this.visitType = visitType;
        this.baseCharge = baseCharge;
        this.patient = patient;
        this.doctor = doctor;
    }

    public int getVisitId() {
        return visitId;
    }

    public void setVisitId(int visitId) {
        this.visitId = visitId;
    }

    public VisitType getVisitType() {
        return visitType;
    }

    public double getBaseCharge() {
        return baseCharge;
    }

    public void setBaseCharge(double baseCharge) {
        this.baseCharge = baseCharge;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public abstract double calculateBill();
    public double calculateBill(double discountPercentage) {
        double bill = calculateBill();
        return bill - (bill * discountPercentage / 100);
    }
}
