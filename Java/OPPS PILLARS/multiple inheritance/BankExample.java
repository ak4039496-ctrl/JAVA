public class BankExample {
    interface Depositable {
        void deposit(int amt);
    }

    interface Withdrawable {
        void withdraw(int amt);
    }

    static class Account implements Depositable, Withdrawable {
        private int balance;

        public void deposit(int amt) {
            balance += amt;
            System.out.println(" deposit success "+amt);
        }

        public void withdraw(int amt) {
            if (amt <= balance)
                balance -= amt; // check funds
            else
                System.out.println("Insufficient balance");
        }

        int getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) {
        Account a = new Account();
        a.deposit(500);
        a.withdraw(200);
        a.withdraw(1000);
        System.out.println("Balance: " + a.getBalance());
    }
}
