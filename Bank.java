package bank;

import java.util.Scanner;

public class Bank{
    static double balance = 1000;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            showMenu();
            System.out.print("Enter your choice:");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                processUserChoice(choice, scanner);
            } else {
                System.out.println("Error: Invalid choice. Please select a number between 1 and 4");
                scanner.next();
                choice = 0;
            }
        }
        while (choice != 4);
    }

    public static void showMenu() {
        System.out.println("--- Bank Menu ---\n" + "1.Balance Inquiry\n2.Deposit\n3.Withdraw\n4.Exit\n5.Transaction History");
    }

    public static void processUserChoice(int choice, Scanner scanner) {
        double amount;
        switch (choice) {
            case 1:
                System.out.println("Balance Inquiry:" + balance);
                break;
            case 2:
                System.out.print("Enter deposit amount: ");
                if (scanner.hasNextDouble()) {
                    amount = scanner.nextDouble();
                } else {
                    scanner.next();
                    amount = -1;
                }
                deposit(amount, scanner);
                break;
            case 3:
                System.out.print("Enter withdraw amount: ");
                if (scanner.hasNextDouble()) {
                    amount = scanner.nextDouble();
                } else {
                    scanner.next();
                    amount = -1;
                }
                withdraw(amount, scanner);
                break;
            case 4:
                System.out.println("Exiting program...");
                break;
            case 5:

                break;
            default:
                System.out.println("Error: Invalid choice. Please select a number between 1 and 4");
                break;
        }
    }
    public static void deposit(double amount, Scanner scanner) {
        while (true) {
            if (isValidAmount(amount)) {
                balance += amount;
                System.out.println("New Balance: " + balance);
                break;
            } else {
                System.out.println("Please enter a valid positive amount");
                System.out.print("Enter deposit amount: ");
                if (scanner.hasNextDouble()) {
                    amount = scanner.nextDouble();
                } else {
                    scanner.next();
                    amount = -1;
                }
            }
        }
    }
    public static void withdraw(double amount, Scanner scanner) {
        while (true) {
            if (hasSufficientBalance(amount)) {
                balance -= amount;
                System.out.println("New Balance: " + balance);
                break;
            } else {
                System.out.println("Insufficient balance");
                System.out.print("Enter withdraw amount: ");
                if (scanner.hasNextDouble()) {
                    amount = scanner.nextDouble();
                } else {
                    scanner.next();
                    amount = -1;
                }
            }
        }
    }
    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }

    public static boolean hasSufficientBalance(double amount) {
        return amount <= balance && isValidAmount(amount);
    }


}
