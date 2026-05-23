public class BankAccount {
    private double balance;
    private final double minBalance;

    public BankAccount(double initialBalance, double minBalance) {
        this.balance = initialBalance;
        this.minBalance = minBalance;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) return false;
        if ((balance - amount) < minBalance) return false;
        balance -= amount;
        return true;
    }
}

