import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;


public class accountData {
    private static ArrayList<String> names = new ArrayList<>();
    private static ArrayList<String> surNames = new ArrayList<>();
    private static ArrayList<String> accountTypes = new ArrayList<>();
    private static ArrayList<Integer> pins = new ArrayList<>();
    private static ArrayList<Integer> confirmedPins = new ArrayList<>();
    private static ArrayList<Double> balances = new ArrayList<>();

    private static final String FILE = "accounts.txt";

    // Read existing accounts
    public static void loadAccounts() throws IOException {

        names.clear();
        surNames.clear();
        accountTypes.clear();
        pins.clear();
        confirmedPins.clear();
        balances.clear();

        File file = new File(FILE);

        if (!file.exists()) {
            return;
        }
        BufferedReader reader = new BufferedReader(new FileReader(file));

        String line;

        while ((line = reader.readLine()) != null) {

            // Skip empty lines and comment lines
            if (line.trim().isEmpty() || line.trim().startsWith("//")) {
                continue;
            }

            // Split the line into an array
            String[] details = line.split(",");

            if (details.length == 6) {

                names.add(details[0].trim());
                surNames.add(details[1].trim());
                accountTypes.add(details[2].trim());
                pins.add(Integer.parseInt(details[3].trim()));
                confirmedPins.add(Integer.parseInt(details[4].trim()));
                balances.add(Double.parseDouble(details[5].trim()));

            }
        }

        reader.close();

    }

    //Register and save a new account
    public static void registerAccount(String name, String surName, String accountType, int pin, int confirmedPin) throws IOException {
        double amount = 30.00;

        names.add(name);
        surNames.add(surName);
        accountTypes.add(accountType);
        pins.add(pin);
        confirmedPins.add(confirmedPin);
        balances.add(amount);

        FileWriter fileWriter = new FileWriter(FILE, true);
        BufferedWriter writer = new BufferedWriter(fileWriter);


        writer.write(name + "," + surName + "," + accountType + "," + pin + "," + confirmedPin + "," + amount);

        writer.newLine();
        writer.close();
    }

    //Checks whether the user exists
    public static boolean userExists(String name, String surName, String accountType) {

        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).equalsIgnoreCase(name) &&
                    surNames.get(i).equalsIgnoreCase(surName) &&
                    accountTypes.get(i).equalsIgnoreCase(accountType)) {
                return true;
            }
        }
        return false;
    }

    public static boolean login(String name, String surName,
                                String accountType, int pin) {

        for (int i = 0; i < names.size(); i++) {

            if (names.get(i).trim().equalsIgnoreCase(name.trim()) &&
                    surNames.get(i).trim().equalsIgnoreCase(surName.trim()) &&
                    accountTypes.get(i).trim().equalsIgnoreCase(accountType.trim()) &&
                    pins.get(i) == pin) {

                return true;
            }
        }

        return false;
    }

    public static boolean withdraw(String name, String surName, String accountType, double amount) {
        for (int i = 0; i < names.size(); i++) {
            if ( names.get(i).equalsIgnoreCase(name) &&
                    surNames.get(i).equalsIgnoreCase(surName)&&
                    accountTypes.get(i).equalsIgnoreCase(accountType) ) {

                if (amount <= 0 || amount > balances.get(i)) {
                    return false;
                }

                balances.set(i, balances.get(i) - amount);
                return true;
            }
        }
        return false;
    }
    public static boolean deposit(String name, String surName, String accountType, double amount) {
        for (int i = 0; i < names.size(); i++) {
            if ( names.get(i).equalsIgnoreCase(name) &&
                    surNames.get(i).equalsIgnoreCase(surName)&&
                    accountTypes.get(i).equalsIgnoreCase(accountType) ) {

                if (amount <= 0) {
                    return false;
                }

                balances.set(i, balances.get(i) + amount);
                return true;
            }
        }
        return false;
    }

    public static double getBalance(String name, String surName, String accountType) {

        for (int i = 0; i < names.size(); i++) {

            if ( names.get(i).equalsIgnoreCase(name) &&
                    surNames.get(i).equalsIgnoreCase(surName)&&
                    accountTypes.get(i).equalsIgnoreCase(accountType) ){
                return balances.get(i);
            }

        }
        return -1;
    }

    public static void saveAccounts() throws IOException {

        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE));

        writer.write("// name, surname, account type, pin, confirmed pin, amount");
        writer.newLine();

        for (int i = 0; i < names.size(); i++) {

            writer.write(names.get(i) + "," +
                    surNames.get(i) + "," +
                    accountTypes.get(i) + "," +
                    pins.get(i) + "," +
                    confirmedPins.get(i) + "," +
                    balances.get(i));

            writer.newLine();
        }

        writer.close();
    }

    public static void accountMenu(String name, String surName,
                                   String accountType, Scanner input) throws IOException {

        int choice;

        do {
            System.out.println("\n===== BANKING MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Log Out");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    double balance = getBalance(name, surName, accountType);
                    System.out.println("Your current balance is: R" + balance);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: R");
                    double depositAmount = input.nextDouble();
                    input.nextLine();

                    if (deposit(name, surName, accountType, depositAmount)) {
                        saveAccounts();
                        System.out.println("Deposit successful!");
                        System.out.println("New balance: R" +
                                getBalance(name, surName, accountType));
                    } else {
                        System.out.println("Invalid deposit amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: R");
                    double withdrawAmount = input.nextDouble();
                    input.nextLine();

                    if (withdraw(name, surName, accountType, withdrawAmount)) {
                        saveAccounts();
                        System.out.println("Withdrawal successful!");
                        System.out.println("New balance: R" +
                                getBalance(name, surName, accountType));
                    } else {
                        System.out.println("Withdrawal unsuccessful. Check your amount and available balance.");
                    }
                    break;

                case 4:
                    System.out.println("You have successfully logged out.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);
    }
}