
package partb_fundamentals;

import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("CURRENCY CONVERTER");
        System.out.println("1. INR to USD");
        System.out.println("2. USD to INR");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter amount in INR: ");
            double inr = sc.nextDouble();

            double usd = inr / 90;
            System.out.println("Amount in USD = " + usd);

        } else if (choice == 2) {
            System.out.print("Enter amount in USD: ");
            double usd = sc.nextDouble();

            double inr = usd * 90;
            System.out.println("Amount in INR = " + inr);

        } else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}

