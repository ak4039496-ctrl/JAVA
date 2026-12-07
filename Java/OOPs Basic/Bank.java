public class Bank {

    int balance = 5000;

    void showBalance() {
        System.out.println(balance);
    }

    public static void main(String[] args) {

        Bank b = new Bank();

        b.showBalance();
    }
}