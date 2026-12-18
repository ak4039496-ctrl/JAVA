public class BankAccountExample {
    static class Account {
        double interest(double balance) {
            return 0;
        }
    }

    static class Savings extends Account {
        double interest(double balance) {
            return balance * 0.04;
        } // 4%
    }

    static class Current extends Account {
        double interest(double balance) {
            return balance * 0.01;
        } // 1%
    }

    public static void main(String[] args) {
        Account a1 = new Savings(), a2 = new Current();
        System.out.println("Savings interest: " + a1.interest(1000));
        System.out.println("Current interest: " + a2.interest(1000));
    }
}
