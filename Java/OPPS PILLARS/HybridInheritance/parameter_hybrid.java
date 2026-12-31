// Object as parameter
public class parameter_hybrid {
    
    interface Greet {
        void greet();
    }

    static class A implements Greet {
        public void greet() {
            System.out.println("Namaste");
        }
    }

    static void call(Greet g) {
        g.greet();
    }

    public static void main(String[] args) {
        call(new A());
    }
}
