public class PolymorphismMultiple {
    interface Flyer {
        void fly();
    }

    interface Walker {
        void walk();
    }

    static class Bird implements Flyer, Walker {
        public void fly() {
            System.out.println("Bird flies");
        }

        public void walk() {
            System.out.println("Bird walks");
        }
    }

    static class Dog implements Walker {
        public void walk() {
            System.out.println("Dog walks");
        }
    }

    public static void main(String[] args) {
        Bird b = new Bird();
        Flyer f = b; // same object, Flyer view
        Walker w = b; // same object, Walker view
        f.fly();
        w.walk();

        Walker[] all = { new Bird(), new Dog() }; // different classes, one type
        for (Walker x : all)
            x.walk();
    }
}
