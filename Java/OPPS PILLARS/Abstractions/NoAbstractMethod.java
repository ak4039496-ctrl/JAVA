// Abstract class without abstract method
public class NoAbstractMethod {
    static abstract class Base {
        void show() {
            System.out.println("Base method");
        }
    }

    static class Child extends Base {
    }

    public static void main(String[] args) {
        new Child().show(); 
    }
}
