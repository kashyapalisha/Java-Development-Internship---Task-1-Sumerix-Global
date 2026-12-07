package partf_exceptionhandling;

import java.util.Scanner;

public class InvalidInputException {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int number = sc.nextInt();

            System.out.println("You entered: " + number);

        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter a valid integer!");
        }

        sc.close();
    }
}
