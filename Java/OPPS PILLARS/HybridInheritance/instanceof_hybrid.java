// instanceof check
public class instanceof_hybrid {
    static class A {
    }

    static class B extends A {
    }

    interface X {
    }

    static class C extends B implements X {
    }

    public static void main(String[] args) {
        C c = new C();
        System.out.println(c instanceof A);
        System.out.println(c instanceof B);
        System.out.println(c instanceof X);
    }
}
