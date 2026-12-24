
package com.hospital.model;

public class HospitalBillingApp {

    public static void main(String[] args) {
        Patient p1 = new Patient(101, "Anita", 25);
        Patient p2 = new Patient(102, "Rahul", 40);
        Doctor d1 = new Doctor(201, "Dr. Kumar", "Cardiology");
        Doctor d2 = new Doctor(202, "Dr. Priya", "Neurology");
        OutPatientVisit outpatient = new OutPatientVisit(1001, VisitType.OUTPATIENT, 500, p1, d1, 300);
        InPatientVisit inpatient = new InPatientVisit(1002, VisitType.INPATIENT, 1000, p2, d2, 3, 2000);
        EmergencyVisit emergency = new EmergencyVisit(1003, VisitType.EMERGENCY, 1500, p1, d1, 1000);
        Visit[] visits = {outpatient, inpatient, emergency};
        System.out.println("HOSPITAL BILL");
        for (Visit visit : visits) {
            System.out.println("Visit ID: " + visit.getVisitId());
            System.out.println("Visit Type: " + visit.getVisitType());
            System.out.println("Patient: " + visit.getPatient().getPatientName());
            System.out.println("Doctor: " + visit.getDoctor().getDoctorName());
            System.out.println("Department: " + visit.getDoctor().getDepartment());
            System.out.println("Original Bill: " + visit.calculateBill());
            System.out.println("Bill after 10% discount: " + visit.calculateBill(10));
        }
        String[] departments = {"Cardiology", "Neurology", "Emergency"};
        String[] months = {"January", "February", "March"};
        double[][] monthlyTotals = {
                {50000, 60000, 45000},
                {40000, 35000, 50000},
                {70000, 80000, 65000}
        };
        System.out.println("DEPARTMENT MONTHLY TOTAL");
        for (int i = 0; i < monthlyTotals.length; i++) {
            System.out.println("Department: " + departments[i]);
            for (int j = 0; j < monthlyTotals[i].length; j++) {
                System.out.println(months[j] + ": " + monthlyTotals[i][j]);
            }
        }
    }
}
