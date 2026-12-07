//Program that greets a user
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");

        String username = sc.nextLine();
        System.out.println("Hello " + username + "!");
        System.out.println("Welcome to the Software Engineering Portal.");
        sc.close();
    }
}
