import java.util.Scanner;

public class ATMSimulationSystem {
    private static final Scanner sc = new Scanner(System.in);
    private static final int CORRECT_PIN = 1327;
    private static double balance = 5000.00;

    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("       WELCOME TO JAVA ATM      ");
        System.out.println("================================");

        // PIN verification: allow three attempts
        boolean loggedIn = false;
        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Enter your 4-digit PIN:    ");
            int pin = readInt();

            if (pin == CORRECT_PIN) {
                loggedIn = true;
                System.out.println("Login successful!");
                break;
            } else {
                System.out.println("Incorrect PIN. Attempts left: " + (3 - attempt));
            }
        }

        if (!loggedIn) {
            System.out.println("Your session is locked. Please contact the bank.");
            sc.close();
            return;
        }

        // ATM session starts after successful PIN verification
        boolean sessionActive = true;
        while (sessionActive) {
            System.out.println("\n----------- ATM MENU -----------");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Deposit Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            

            int choice = readInt();

            switch (choice) {
                case 1:
                    System.out.printf("Available balance: Rs. %.2f%n", balance);
                    break;
                case 2:
                    withdraw();
                    break;
                case 3:
                    deposit();
                    break;
                case 4:
                    sessionActive = false;
                    System.out.println("Thank you for using Java ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 to 4.");
            }
        }
        sc.close();
    }

    private static void withdraw() {
        System.out.print("Enter withdrawal amount: Rs. ");
        double amount = readDouble();

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.printf("Please collect Rs. %.2f%n", amount);
            System.out.printf("Remaining balance: Rs. %.2f%n", balance);
        }
    }

    private static void deposit() {
        System.out.print("Enter deposit amount: Rs. ");
        double amount = readDouble();

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
        } else {
            balance += amount;
            System.out.println("Deposit successful.");
            System.out.printf("Updated balance: Rs. %.2f%n", balance);
        }
    }

    // These methods prevent the program from crashing on invalid input.
    private static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid whole number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    private static double readDouble() {
        while (!sc.hasNextDouble()) {
            System.out.print("Please enter a valid amount: ");
            sc.next();
        }
        return sc.nextDouble();
        
    }
    
}
