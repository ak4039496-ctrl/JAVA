class BankAccount {

    private double balance;

    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Money Deposited");
        }
    }

    public void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Money Withdrawn");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public double getBalance() {
        return balance;
    }
}

class Business_Logic_Bank_Account {
    public static void main(String[] args) {

        BankAccount b = new BankAccount();

        b.deposit(5000);
        b.withdraw(1000);

        System.out.println(b.getBalance());
    }
}