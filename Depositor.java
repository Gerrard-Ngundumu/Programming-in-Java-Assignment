// Depositor thread class
public class Depositor extends Thread {

    // Reference to the bank account
    private BankAccount account;

    // Amount to deposit
    private double amount;

    // Constructor
    public Depositor(BankAccount account, double amount) {
        this.account = account;
        this.amount = amount;
    }

    // Thread execution starts here
    @Override
    public void run() {

        try {
            // Simulate some delay
            Thread.sleep(1000);

            // Deposit money into the account
            account.deposit(amount);

        } catch (InterruptedException e) {

            System.out.println("Depositor thread interrupted.");
        }
    }
}