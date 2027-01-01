public class ClassHierarchyPrinter {
    static class A { }
    static class B extends A { }
    static class C extends B { }

    public static void main(String[] args) {
        Class<?> c = C.class;
        while (c != null) {                      // walk upward until no parent
            System.out.println(c.getSimpleName());
            c = c.getSuperclass();
        }
    }
}
