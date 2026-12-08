import java.util.Scanner;
import java.io.IOException;

public class Bank {

    public static void main(String[] args) throws IOException {

        Scanner input = new Scanner(System.in);


        while (true){
            System.out.println("\n================================");
            System.out.println("          MPOFU Holdings' ");
            System.out.println("================================");
            System.out.println("1. Register an Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.println("================================\n");
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\n--- ACCOUNT REGISTRATION ---");
                    registration.register(input);
                    break;

                case 2:
                    System.out.println("\n--- ACCOUNT LOGIN ---");
                    login.loginUser(input);
                    break;

                case 3:
                    System.out.println("\nThank you for banking with us!");
                    System.out.println("Goodbye!");
                    input.close();
                    return;

                default:
                    System.out.println("\nInvalid choice. Please select 1, 2 or 3.");
            }

        }

    }
}