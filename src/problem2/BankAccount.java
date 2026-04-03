package problem2;

public class BankAccount {
    private double balance;
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            double shortfall = amount - balance;
            throw new InsufficientFundsException(shortfall);
        }
        else {
            balance -= amount;
            System.out.printf("Withdrew $%.2f. Remaining balance: $%.2f%n", amount, balance);
        }
    }
    public double getBalance() {
        return balance;
    }
}
