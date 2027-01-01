public class ConstructorOrder {
    static class A { A() { System.out.println("A constructor"); } }
    static class B extends A { B() { System.out.println("B constructor"); } }
    static class C extends B { C() { System.out.println("C constructor"); } }

    public static void main(String[] args) {
        new C();      // runs from top parent down to child
    }
}
