// Withdrawer class implementing Runnable
public class Withdrawer implements Runnable {

    // Reference to the bank account
    private BankAccount account;

    // Amount to withdraw
    private double amount;

    // Constructor
    public Withdrawer(BankAccount account, double amount) {
        this.account = account;
        this.amount = amount;
    }

    // Thread execution method
    @Override
    public void run() {

        try {
            // Pause the thread for 1 second
            Thread.sleep(1000);

            // Withdraw money
            account.withdraw(amount);

        } catch (InterruptedException e) {

            System.out.println("Withdrawer thread interrupted.");

        } catch (InsufficientFundsException e) {

            System.out.println(e.getMessage());
        }
    }
}