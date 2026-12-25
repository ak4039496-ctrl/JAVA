public class PaymentMethodsExample {
    interface Payment {
        void pay(int amount);
    }

    static class Card implements Payment {
        public void pay(int a) {
            System.out.println("Paid " + a + " by card");
        }
    }

    static class Upi implements Payment {
        public void pay(int a) {
            System.out.println("Paid " + a + " by UPI");
        }
    }

    static class Cash implements Payment {
        public void pay(int a) {
            System.out.println("Paid " + a + " in cash");
        }
    }

    public static void main(String[] args) {
        Payment[] methods = { new Card(), new Upi(), new Cash() };
        for (Payment p : methods)
            p.pay(500);
    }
}
