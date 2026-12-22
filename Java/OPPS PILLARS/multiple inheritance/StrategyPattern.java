public class StrategyPattern {
    interface PayStrategy {
        void pay(int amount);
    }

    interface Refundable {
        void refund(int amount);
    }

    static class CardPay implements PayStrategy, Refundable { // one strategy, two abilities
        public void pay(int a) {
            System.out.println("Card paid " + a);
        }

        public void refund(int a) {
            System.out.println("Card refunded " + a);
        }
    }

    static class CashPay implements PayStrategy {
        public void pay(int a) {
            System.out.println("Cash paid " + a);
        }
    }

    static class Cart {
        void checkout(PayStrategy s, int amt) {
            s.pay(amt);
        } // strategy chosen at runtime
    }

    public static void main(String[] args) {
        CardPay card = new CardPay();

        Cart c = new Cart();

        c.checkout(card, 100);
        card.refund(100);

        c.checkout(new CashPay(), 50);
    }
}
