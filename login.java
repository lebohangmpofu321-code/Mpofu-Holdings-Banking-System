import java.io.IOException;
import java.util.Scanner;

public class login {

    public static void loginUser(Scanner input) throws IOException{

        //Load accounts
        accountData.loadAccounts();

        System.out.println("\n===== Account Login =====");

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your surname: ");
        String surname = input.nextLine();

        System.out.print("Enter your account type(Savings/Cheque): ");
        String accountType = input.nextLine();

        while (!accountType.equalsIgnoreCase("Savings") &&
                !accountType.equalsIgnoreCase("Cheque")) {

            System.out.print("Invalid account type. Please enter Savings or Cheque:");
            accountType = input.nextLine();
        }


        int attempts = 0;
        boolean loggedIn = false;

        while (!loggedIn && attempts < 3) {

            int pin;

            while (true) {

                System.out.print("Enter your PIN: ");

                if (input.hasNextInt()) {

                    pin = input.nextInt();
                    input.nextLine();

                    break;

                } else {

                    System.out.println("Invalid input! PIN must contain numbers only.");

                    input.nextLine();
                }
            }

            if (accountData.login(name,surname,accountType,pin)) {

                System.out.println("\nYour account has been logged successfully");
                System.out.println("Welcome "+name+" !");

                loggedIn = true;
                //menu popup(check bal, withdrawal, deposit.)
                accountData.accountMenu(name,surname,accountType,input);

            }else {
                attempts++;

                System.out.println("\nInvalid account pin. Please try again");

                if (attempts<3){
                    System.out.println("Attempts remaining: "+(3-attempts));
                }
            }

        }
        if(!loggedIn){
            System.out.println("\nYou have exceeded login attempts. Access denied!");
        }

    }
}
