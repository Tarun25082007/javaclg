package transaction;

public class Account {
    public String accountNumber;
    public double balance;

    // Constructor
    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = Math.max(0, initialBalance);
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Successfully deposited $%.2f to account %s.%n", amount, accountNumber);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Withdrawal method
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return false;
        }
        if (amount > balance) {
            System.out.printf("Insufficient funds in account %s. Current balance: $%.2f%n", accountNumber, balance);
            return false;
        }
        balance -= amount;
        System.out.printf("Successfully withdrew $%.2f from account %s.%n", amount, accountNumber);
        return true;
    }
}