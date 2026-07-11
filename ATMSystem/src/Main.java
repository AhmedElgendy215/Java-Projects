import java.util.Scanner;


// ATM Bank System

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int Pin = 1234;
        double balance = 2500.75;
        int attempts = 0;
        int Transactions = 0;
        boolean isAuthenticated = false;

        System.out.println("Welcome to the ATM System!");

        while (attempts < 3 && !isAuthenticated) {
            System.out.print("Please enter your 4-digit PIN: ");
            int enteredPin = scanner.nextInt();

            if (enteredPin == Pin) {
                isAuthenticated = true;
            } else {
                attempts++;
                if (attempts == 3) {
                    System.out.println("Your account has been locked.");
                    scanner.close();
                    return;
                } else {
                    System.out.println("Incorrect PIN. You have " + (3 - attempts) + " attempt(s) left.");
                }
            }
        }

        do {
            System.out.println("\n========= ATM =========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Account Status");
            System.out.println("5. Exit");
            System.out.println("=======================");
            System.out.print("Choose an option (1-5): ");

            int choice = scanner.nextInt();

            if (choice == 5) {
                System.out.println("Thank you for using our ATM.");
                System.out.println("Total successful transactions today: " + Transactions);
                break;
            }

            switch (choice) {
                case 1:
                    System.out.printf("Current balance: $%.2f\n", balance);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();

                    if (depositAmount > 0) {
                        balance += depositAmount;
                        Transactions++;
                        System.out.printf("Deposit successful. Updated balance: $%.2f\n", balance);
                    } else {
                        System.out.println("Invalid amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();

                    if (withdrawAmount == 0) {
                        System.out.println("Transaction cancelled.");
                    } else if (withdrawAmount > 0 && withdrawAmount <= balance) {
                        balance -= withdrawAmount;
                        Transactions++;
                        System.out.printf("Withdrawal successful. Updated balance: $%.2f\n", balance);

                        if (balance == 0) {
                            System.out.println("Warning: Your account is empty.");
                        }
                    } else if (withdrawAmount > balance) {
                        System.out.println("Insufficient balance.");
                    } else {
                        System.out.println("Invalid amount.");
                    }
                    break;

                case 4:
                    System.out.print("Account Status: ");
                    if (balance >= 5000) {
                        System.out.println("VIP Customer");
                    } else if (balance >= 1000) {
                        System.out.println("Regular Customer");
                    } else {
                        System.out.println("Low Balance");
                    }
                    break;

                default:
                    System.out.println("Invalid option. Please select 1-5.");
                    break;
            }
        } while (true);

        scanner.close();
    }
}