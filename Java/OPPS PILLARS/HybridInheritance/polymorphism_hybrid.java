// Runtime polymorphism
public class polymorphism_hybrid {
    interface Pay {
        void pay();
    }

    static class Base {
    }

    static class Upi extends Base implements Pay {
        public void pay() {
            System.out.println("UPI");
        }
    }

    static class Card extends Base implements Pay {
        public void pay() {
            System.out.println("Card");
        }
    }

    public static void main(String[] args) {
        Pay[] list = { new Upi(), new Card() };
        for (Pay x : list)
            x.pay();
    }
}
