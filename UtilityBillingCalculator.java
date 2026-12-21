import java.util.Scanner;

public class UtilityBillingCalculator {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Utility Billing Calculator");
        System.out.println("enter number of units used : ");
        int units = sc.nextInt();
        sc.nextLine();
        double charges = 0.0;
        if(units == 0)
        {
            System.out.println("No charges");
        }
        if(units >0 && units <= 100)
        {
         charges = units * 1.5;
        }
        else if(units >= 101 && units <= 200 )
        {
            charges = (100 * 1.50) + (units - 100) * 2.50;
        }
        else if(units >= 201 && units <= 400)
        {
           charges = (100 * 1.5) + (100 * 2.5) + (units - 200) * 4;
        }
        else {
            charges = (100 * 1.5) + (100 * 2.5) + (200 * 4) + (units - 400) * 6;
        }
        System.out.println("enter consumer category : ");
        String category = sc.nextLine();
        double fixedCharges = switch(category.toLowerCase())
        {
            case "domestic" -> 50.0;
            case "commercial" -> 150.0;
            case "industrial" -> 300.0;
            default -> 0.0;
        };
        double totalCharges = charges + fixedCharges;
        System.out.println("Energy charges: " + charges);
        System.out.println("Fixed charges: " + fixedCharges);
        System.out.println("Total bill: " + totalCharges);
        System.out.println("Is this a late payment? enter (true / false) : ");
        boolean latePayment = sc.nextBoolean();
        System.out.println("Is this an online payment? enter (true / false) : ");
        boolean onlinePayment = sc.nextBoolean();
        double surcharge = 0.0;
        double rebate = 0.0;
        if(latePayment)
        {
            surcharge = totalCharges * 0.05;
        }
        if(onlinePayment)
        {
            rebate = totalCharges * 0.02;
        }
     double finalBill = totalCharges + surcharge - rebate;
        System.out.println("Late surcharge: " + surcharge);
        System.out.println("Online rebate: " + rebate);
        System.out.println("Final bill: " + finalBill);
        System.out.println("12 Month Bill");
        for(int i = 1; i <= 12; i++)
        {
            System.out.println("Month " + i + " - electricity Bill: " + finalBill);
        }
        int reading;
        do
        {
            System.out.println("Enter reading: ");
            reading = sc.nextInt();
        } while(reading != 0);

    }
}
