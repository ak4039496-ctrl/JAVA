// Final method cannot be overridden
public class FinalMethod {
    static abstract class Bank {
        final void welcome() {
            System.out.println("Welcome to Bank");
        }

        abstract double rate();
    }

    static class MyBank extends Bank {
        double rate() {
            return 7.5;
        }
    }

    public static void main(String[] args) {
        Bank b = new MyBank();
        b.welcome();
        System.out.println("Rate: " + b.rate());
    }
}
