// Template method pattern
public class TemplateMethod {
    static abstract class Drink {
        final void make() {
            System.out.println("Boil water");
            addItem();
            System.out.println("Serve");
        }

        abstract void addItem();
    }

    static class Tea extends Drink {
        void addItem() {
            System.out.println("Add tea leaves");
        }
    }

    public static void main(String[] args) {
        new Tea().make();
    }
}
