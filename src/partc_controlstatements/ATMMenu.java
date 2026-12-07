
package partc_controlstatements;

import java.util.Scanner;

public class ATMMenu {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 10000;

        System.out.println("===== ATM MACHINE =====");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.println("Current Balance: Rs. " + balance);
                break;

            case 2:
                System.out.print("Enter deposit amount: ");
                double deposit = sc.nextDouble();

                if (deposit > 0) {
                    balance += deposit;
                    System.out.println("Deposit successful!");
                    System.out.println("New Balance: Rs. " + balance);
                } else {
                    System.out.println("Invalid amount!");
                }
                break;

            case 3:
                System.out.print("Enter withdrawal amount: ");
                double withdraw = sc.nextDouble();

                if (withdraw > 0 && withdraw <= balance) {
                    balance -= withdraw;
                    System.out.println("Withdrawal successful!");
                    System.out.println("Remaining Balance: Rs. " + balance);
                } else {
                    System.out.println("Insufficient balance or invalid amount!");
                }
                break;

            case 4:
                System.out.println("Thank you for using our ATM!");
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}

