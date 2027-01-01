public class BankAccountChain {
    static class Account {
        double balance;

        Account(double balance) {
            this.balance = balance;
        }
    }

    static class Savings extends Account {
        double rate;

        Savings(double balance, double rate) {
            super(balance);
            this.rate = rate;
        }

        double interest() {
            return balance * rate / 100;
        }
    }

    static class PremiumSavings extends Savings {
        PremiumSavings(double balance) {
            super(balance, 6);
        } // fixed higher rate

        double interest() {
            return super.interest() + 100;
        } // plus bonus
    }

    public static void main(String[] args) {
        System.out.println(new Savings(1000, 4).interest()); // 40.0
        System.out.println(new PremiumSavings(1000).interest()); // 160.0
    }
}
