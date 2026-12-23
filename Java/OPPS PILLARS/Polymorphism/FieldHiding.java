public class FieldHiding {
    static class Parent {
        int x = 10;

        void show() {
            System.out.println("Parent method");
        }
    }

    static class Child extends Parent {
        int x = 20;

        void show() {
            System.out.println("Child method");
        }
    }

    public static void main(String[] args) {
        
        Parent p = new Child();
        System.out.println(p.x); // 10: fields follow the reference type
        p.show(); // Child method: methods follow the object
        System.out.println(new Child().x); // 20
    }
}
