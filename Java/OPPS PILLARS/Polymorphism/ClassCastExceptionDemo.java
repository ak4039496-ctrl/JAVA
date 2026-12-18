public class ClassCastExceptionDemo {
    static class Animal {
    }

    static class Dog extends Animal {
    }

    static class Cat extends Animal {
    }

    public static void main(String[] args) {
        Animal a = new Dog();
        try {
            Cat c = (Cat) a; // wrong downcast
        } catch (ClassCastException e) {
            System.out.println("Cannot cast Dog to Cat");
        }
    }
}
