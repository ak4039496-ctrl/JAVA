// Program: Payment Abstraction

abstract class Payment {

    abstract void pay();
}

class UPI extends Payment {

    void pay() {

        System.out.println("UPI Payment Successful");
    }
}

public class PaymentDemo {

    public static void main(String[] args) {

        Payment p = new UPI();

        p.pay();
    }
}