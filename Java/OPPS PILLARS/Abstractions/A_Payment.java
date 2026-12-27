// Real life example: Payment
public class A_Payment {
    static abstract class Payment {
        abstract void pay(int amount);
    }

    static class Upi extends Payment {
        void pay(int amount) {
            System.out.println("UPI paid " + amount);
        }
    }

    static class Card extends Payment {
        void pay(int amount) {
            System.out.println("Card paid " + amount);
        }
    }

    public static void main(String[] args) {
        Payment p = new Upi();
        p.pay(500);
        p = new Card();
        p.pay(900);
    }
}
