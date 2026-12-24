public class OverloadingWithBoxing {
    static void show(int x) {
        System.out.println("int");
    }

    static void show(Integer x) {
        System.out.println("Integer");
    }

    static void show(Object x) {
        System.out.println("Object");
    }

    public static void main(String[] args) {
        show(5); // primitive match
        show(Integer.valueOf(5)); // wrapper match
        show("text"); // falls to Object
    }
}
