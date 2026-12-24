package com.hospital.model;

public class OutPatientVisit extends Visit{
    private double consultationFee;

    public OutPatientVisit(int visitId, VisitType visitType, double baseCharge, Patient patient, Doctor doctor, double consultationFee) {
        super(visitId, visitType, baseCharge, patient, doctor);
        this.consultationFee = consultationFee;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    @Override
    public double calculateBill()
    {
        return getBaseCharge() + consultationFee ;
    }
}
