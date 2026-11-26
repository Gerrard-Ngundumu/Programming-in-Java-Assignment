// Main class of our banking system

import java.util.Scanner;
import java.util.InputMismatchException;

public class BankAccountSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {

            // Welcome message
            System.out.println("==============================");
            System.out.println("   WELCOME TO OUR BANK");
            System.out.println("==============================");

            // Get account holder's name
            System.out.print("Enter account holder's name: ");
            String name = input.nextLine();

            // Get initial balance
            System.out.print("Enter initial balance: ");
            double balance = input.nextDouble();

            // Create bank account
            BankAccount account = new BankAccount(name, balance);

            // Get deposit amount
            System.out.print("Enter deposit amount: ");
            double depositAmount = input.nextDouble();

            // Get withdrawal amount
            System.out.print("Enter withdrawal amount: ");
            double withdrawalAmount = input.nextDouble();

            // Create Depositor thread
            Depositor depositor = new Depositor(account, depositAmount);

            // Create Withdrawer thread
            Withdrawer withdrawer = new Withdrawer(account, withdrawalAmount);

            // Create a Thread object for Withdrawer
            Thread withdrawerThread = new Thread(withdrawer);

            // Set thread priorities
            depositor.setPriority(Thread.MAX_PRIORITY);
            withdrawerThread.setPriority(Thread.NORM_PRIORITY);

            // Start both threads
            System.out.println("\nStarting transactions...");

            depositor.start();
            withdrawerThread.start();

            // Wait for both threads to finish
            depositor.join();
            withdrawerThread.join();

            // Display final account details
            System.out.println("\n==============================");
            System.out.println("     TRANSACTION SUMMARY");
            System.out.println("==============================");

            System.out.println("Account Holder: " + account.getAccountHolder());
            System.out.println("Final Balance: " + account.getBalance());

        } catch (InputMismatchException e) {

            // Handle invalid keyboard input
            System.out.println("Error: Please enter valid numbers.");

        } catch (InterruptedException e) {

            // Handle interrupted main thread
            System.out.println("Main thread was interrupted.");

        } finally {

            // Close Scanner
            input.close();

            System.out.println("\nThank you for banking with us!");
        }
    }
}