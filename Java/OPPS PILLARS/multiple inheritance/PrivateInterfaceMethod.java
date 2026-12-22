public class PrivateInterfaceMethod {
    interface Printer {
        default void printA() {
            line();
            System.out.println("Printing A");
        }

        default void printB() {
            line();
            System.out.println("Printing B");
        }

        private void line() {
            System.out.println("-----");
        } // private helper, hidden from implementers
    }

    interface Scannable {
        default void scan() {
            System.out.println("Scanning...");
        }
    }

    static class Machine implements Printer, Scannable {
    }

    public static void main(String[] args) {
        Machine m = new Machine();
        m.printA();
        m.printB();
        m.scan();
    }
}
