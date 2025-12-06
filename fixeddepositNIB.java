import java.util.Scanner;

/**
 * Write a description of class fixeddepositNIB here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class fixeddepositNIB
{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean repeat = true;

        System.out.println("========== Nepal Investment Bank - FD Calculator ==========");

        while (repeat) {

           
            System.out.print("\nEnter principal amount (P) [min Rs. 1000]: ");
            double P = sc.nextDouble();
            if (P < 1000) {
                System.out.println(" Principal must be at least Rs. 1000.");
                continue;
            }

            System.out.print("Enter annual interest rate (%) [8–12]: ");
            double AnnualRate = sc.nextDouble();
            if (AnnualRate < 8 || AnnualRate > 12) {
                System.out.println(" Annual interest rate must be between 8% and 12%.");
                continue;
            }

            System.out.print("Enter FD duration in years (max 5 years): ");
            int years = sc.nextInt();
            if (years <= 0 || years > 5) {
                System.out.println("Duration must be between 1 and 5 years.");
                continue;
            }


        

            // Monthly interest rate
            double MonthlyRate = AnnualRate / 100 / 12;

            // Total number of months
            int months = years * 12;

            // Maturity amount (A) before fee
            double A = P * Math.pow((1 + MonthlyRate), months);

            // Processing fee
            double feeRate = 0.005; // 0.5%
            double fee = P * feeRate;

            // Final amount customer receives
            double FinalAmount = A - fee;


            // ----- OUTPUT SECTION -----
            System.out.println("\n---------- FD Calculation Summary ----------");
            System.out.printf("Principal (P): Rs. %.2f%n", P);
            System.out.printf("Annual Rate: %.2f%%%n", AnnualRate);
            System.out.printf("Monthly Rate: %.6f%n", MonthlyRate);
            System.out.printf("Duration: %d years (%d months)%n", years, months);
            System.out.printf("Maturity Amount (A): Rs. %.2f%n", A);
            System.out.printf("Processing Fee (0.5%%): Rs. %.2f%n", fee);
            System.out.printf("Final Amount Received: Rs. %.2f%n", FinalAmount);
            System.out.println("--------------------------------------------");


            // Ask to continue
            System.out.print("\nDo you want to calculate another FD? (yes/no): ");
            String ans = sc.next();

            if (!ans.equalsIgnoreCase("yes")) {
                repeat = false;
            }
        }

        System.out.println("\nThank you for using NIB FD Calculator!");
     
    }
}

