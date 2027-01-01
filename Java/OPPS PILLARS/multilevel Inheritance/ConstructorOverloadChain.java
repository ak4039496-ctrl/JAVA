public class ConstructorOverloadChain {
    static class A {
        int x;
        A() { this(10); }                                   // calls the other constructor
        A(int x) { this.x = x; }
    }
    static class B extends A {
        B() { super(20); }                                  // chooses parent constructor
    }
    static class C extends B {
        C() { super(); }
    }

    public static void main(String[] args) {
        System.out.println(new A().x);   // 10
        System.out.println(new C().x);   // 20
    }
}
