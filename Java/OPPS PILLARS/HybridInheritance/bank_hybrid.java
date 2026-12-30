// Bank example
public class bank_hybrid {
    static class Account {
        void deposit() {
            System.out.println("deposit");
        }
    }

    interface OnlineBanking {
        default void transfer() {
            System.out.println("transfer");
        }
    }

    interface Loan {
        default void apply() {
            System.out.println("apply");
        }
    }

    static class SavingsAccount extends Account implements OnlineBanking, Loan {
    }

    public static void main(String[] args) {
        SavingsAccount obj = new SavingsAccount();
        obj.deposit();
        obj.transfer();
        obj.apply();
    }
}
