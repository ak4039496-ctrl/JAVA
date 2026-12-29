// Variables from class and interface
public class variable_hybrid {
    static class A {
        int speed = 60;
    }

    interface B {
        int LIMIT = 80;
    }

    static class C extends A implements B {
    }

    public static void main(String[] args) {
        C c = new C();
        System.out.println(c.speed < B.LIMIT);
    }
}
