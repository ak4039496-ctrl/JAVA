public class CovariantReturnChain {
    static class A { A create() { return new A(); } }
    static class B extends A { B create() { return new B(); } }     // returns B
    static class C extends B { C create() { return new C(); } }     // returns C

    public static void main(String[] args) {
        C c = new C().create();     // no cast needed
        System.out.println(c.getClass().getSimpleName());
    }
}
