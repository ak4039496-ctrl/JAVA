// Basic interface
public class BasicInterface {
    interface Animal {
        void sound();
    }

    static class Cat implements Animal {
        public void sound() {
            System.out.println("Meow");
        }
    }

    public static void main(String[] args) {
        Animal a = new Cat();
        a.sound();
    }
}
