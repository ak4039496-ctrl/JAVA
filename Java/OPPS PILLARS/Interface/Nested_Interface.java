// Nested interface
public class Nested_Interface {
    static class Box {
        interface Openable {
            void open();
        }
    }

    static class GiftBox implements Box.Openable {
        public void open() {
            System.out.println("Gift opened");
        }
    }

    public static void main(String[] args) {
        new GiftBox().open();
    }
}
