// Example of hierarchical inheritance.

class PaymentMethod {

    void pay(double amount) {
        System.out.println("Paying " + amount);
    }
}

class CardPayment extends PaymentMethod {

    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " by card");
    }
}

class CashPayment extends PaymentMethod {

    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " in cash");
    }
}

public class DifferentOverrides {

    public static void main(String[] args) {
        CardPayment card = new CardPayment();
        CashPayment cash = new CashPayment();
        card.pay(25.50);
        cash.pay(12.00);
    }
}
