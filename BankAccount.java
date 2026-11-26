// BankAccount class
public class BankAccount {

    // Account details
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    // Synchronized deposit method
    public synchronized void deposit(double amount) {

        if (amount > 0) {
            balance += amount;

            System.out.println("Deposited: " + amount);
            System.out.println("New Balance: " + balance);

            // Notify waiting threads
            notifyAll();
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Synchronized withdrawal method
    public synchronized void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        }
        else if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds in your account!"
            );
        }
        else {
            balance -= amount;

            System.out.println("Withdrawn: " + amount);
            System.out.println("Remaining Balance: " + balance);
        }
    }
    // Withdrawal method using wait() and notifyAll()
public synchronized void withdrawWhenAvailable(double amount)
        throws InsufficientFundsException, InterruptedException {
                // Check for invalid withdrawal amount
    if (amount <= 0) {
        throw new InsufficientFundsException("Invalid withdrawal amount!");
    }

    // Check whether the balance is enough
    while (balance < amount) {

        System.out.println("Not enough money. Waiting for deposit...");

        // Wait for a deposit
        wait();
    }

    // Withdraw when enough money is available
    balance -= amount;

    System.out.println("Withdrawn: " + amount);
    System.out.println("Remaining Balance: " + balance);
}

    // Get the account balance
    public synchronized double getBalance() {
        return balance;
    }

    // Get the account holder's name
    public String getAccountHolder() {
        return accountHolder;
    }
}