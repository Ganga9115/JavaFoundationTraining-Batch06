import java.util.Scanner;

public class LoanEligibilityEngine {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
       System.out.println("Loan Eligibility");
        System.out.print("enter applicant name: ");
        String name = sc.nextLine();
        System.out.print("enter age: ");
        int age = sc.nextInt();
        System.out.print("enter monthly income: ");
        double income = sc.nextDouble();
        System.out.print("enter monthly emi: ");
        double emi = sc.nextDouble();
        System.out.print("enter credit score: ");
        int creditScore = sc.nextInt();
        System.out.print("enter employment type: ");
        String employment = sc.next();
        System.out.print("enter number of existing loans: ");
        int existingLoans = sc.nextInt();
        if (age < 0 || income <= 0 || creditScore < 300 || creditScore > 900 || emi < 0 || existingLoans < 0) {
            System.out.println("Invalid applicant");
        }
        String ageStatus;
        if (age >= 21 && age <= 60) {
            ageStatus = "Eligible";
        }
        else {
            ageStatus = "Rejected";
        }
        String emiStatus;
        if ((emi / income) <= 0.5) {
            emiStatus = "Eligible";
        }
        else {
            emiStatus = "Rejected";
        }
        String creditBand;
        if (creditScore >= 750) {
            creditBand = "Excellent";
        }
        else if (creditScore >= 700) {
            creditBand = "Good";
        }
        else if (creditScore >= 650) {
            creditBand = "Fair";
        }
        else {
            creditBand = "Poor";
        }
        double interestRate;
        String loanProduct;
        switch(creditBand) {

            case "Excellent":
                interestRate = 8.0;
                loanProduct = "Premium Loan";
                break;

            case "Good":
                interestRate = 9.0;
                loanProduct = "Standard Loan";
                break;

            case "Fair":
                interestRate = 11.0;
                loanProduct = "Basic Loan";
                break;

            default:
                interestRate = 0.0;
                loanProduct = "Not Eligible";
                break;
        }
        String employmentStatus;
        if (employment.equalsIgnoreCase("SALARIED") ||
                employment.equalsIgnoreCase("SELF-EMPLOYED")) {
                employmentStatus = "Eligible";
        }
        else {
            employmentStatus = "Rejected";
        }
        String loanStatus;

        if (existingLoans <= 2) {
            loanStatus = "Eligible";
        }
        else {
            loanStatus = "Rejected";
        }
        String finalDecision;
        if (ageStatus.equals("Eligible") && emiStatus.equals("Eligible") && !creditBand.equals("Poor") && employmentStatus.equals("Eligible") && loanStatus.equals("Eligible")) {
            finalDecision = "Approved";
        }
        else {
            finalDecision = "Rejected";
        }

        System.out.println("Loan Decision");
        System.out.println("Applicant Name: " + name);
        System.out.println("Credit Band: " + creditBand);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Loan Product: " + loanProduct);
        System.out.println("Final Decision: " + finalDecision);
    }
}