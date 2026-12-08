import java.io.IOException;
import java.util.Scanner;

public class registration {

    public static void register(Scanner input) throws IOException {

        accountData.loadAccounts();

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your surname: ");
        String surName = input.nextLine();

        System.out.print("Enter your account type(Savings/Cheque): ");
        String accountType = input.nextLine();

        while (!accountType.equalsIgnoreCase("Savings") &&
                !accountType.equalsIgnoreCase("Cheque")) {

            System.out.print("Invalid account type. Please enter Savings or Cheque:");
            accountType = input.nextLine();
        }


        //Check for duplicate accounts
        if (accountData.userExists(name, surName, accountType)) {
            System.out.println("This account type already exists!\nReturning to main menu.");
            return;
        }
        System.out.print("Enter your pin: ");
        int pin = input.nextInt();

        System.out.print("Confirm your pin: ");
        int confirmedPin = input.nextInt();

        //Pin validation
        while (pin!=confirmedPin) {
            System.out.println("Pins don't match, please try again");

            System.out.print("Enter your pin: ");
            pin = input.nextInt();

            System.out.print("Confirm your pin: ");
            confirmedPin = input.nextInt();

        }

        accountData.registerAccount(name,surName,accountType,pin,confirmedPin);

        System.out.println("Your account has been registered successfully");

    }
}
