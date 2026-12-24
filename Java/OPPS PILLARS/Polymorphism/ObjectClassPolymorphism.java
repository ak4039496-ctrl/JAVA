public class ObjectClassPolymorphism {
    public static void main(String[] args) {
        // Object reference can hold anything
        Object[] items = { "text", 10, 2.5, 'c', true };
        for (Object o : items)
            System.out.println(o + " is " + o.getClass().getSimpleName());
    }
}
