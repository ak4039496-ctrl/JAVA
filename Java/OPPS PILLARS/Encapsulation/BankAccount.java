// Program: Bank Account

public class BankAccount {

    // Private balance
    private double balance;

    // Deposit money
    public void deposit(double amount) {

        // Check valid amount
        if (amount > 0) {

            // Add money
            balance += amount;
        }
    }

    // Get balance
    public double getBalance() {

        return balance;
    }

    public static void main(String[] args) {

        BankAccount acc = new BankAccount();

        acc.deposit(2000);

        System.out.println("Balance = " + acc.getBalance());
    }
}