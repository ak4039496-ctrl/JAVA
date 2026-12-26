// Program: Bank Abstraction

abstract class Bank {

    abstract double interestRate();
}

class SBI extends Bank {

    double interestRate() {

        return 7.5;
    }
}

public class BankDemo {

    public static void main(String[] args) {

        Bank b = new SBI();

        System.out.println("Interest = " + b.interestRate());
    }
}