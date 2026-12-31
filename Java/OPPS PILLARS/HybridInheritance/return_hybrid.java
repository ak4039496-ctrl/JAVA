// Interface as return type
public class return_hybrid {
    static class A {
    }

    interface Msg {
        String get();
    }

    static class B extends A implements Msg {
        public String get() {
            return "Done";
        }
    }

    static Msg create() {
        return new B();
    }

    public static void main(String[] args) {
        System.out.println(create().get());
    }
}
