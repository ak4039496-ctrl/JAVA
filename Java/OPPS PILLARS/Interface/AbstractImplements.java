// Abstract class implements interface
public class AbstractImplements {
    interface Printer {
        void print();

        void scan();
    }

    static abstract class BasicPrinter implements Printer {
        public void print() {
            System.out.println("Printing");
        }
    }

    static class OfficePrinter extends BasicPrinter {
        public void scan() {
            System.out.println("Scanning");
        }
    }

    public static void main(String[] args) {
        Printer p = new OfficePrinter();
        p.print();
        p.scan();
    }
}
