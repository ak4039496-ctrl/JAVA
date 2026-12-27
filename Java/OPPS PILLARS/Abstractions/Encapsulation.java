// Abstraction with private data
public class Encapsulation {
    static abstract class Account {
        private double balance;

        void deposit(double amt) {
            balance += amt;
        }

        double getBalance() {
            return balance;
        }

        abstract String type();
    }

    static class Savings extends Account {
        String type() {
            return "Savings";
        }
    }

    public static void main(String[] args) {
        Account a = new Savings();
        a.deposit(1000);
        System.out.println(a.type() + ": " + a.getBalance());
    }
}
