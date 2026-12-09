// Program: Account Abstraction

abstract class Account {

    abstract void accountType();
}

class SavingsAccount extends Account {

    void accountType() {

        System.out.println("Savings Account");
    }
}

public class AccountDemo {

    public static void main(String[] args) {

        Account a = new SavingsAccount();

        a.accountType();
    }
}
