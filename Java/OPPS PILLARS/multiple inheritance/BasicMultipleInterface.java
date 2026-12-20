public class BasicMultipleInterface {
    interface Flyable { void fly(); }      // first parent
    interface Swimmable { void swim(); }   // second parent

    // One class implements both parents
    static class Duck implements Flyable, Swimmable {
        public void fly()  { System.out.println("Duck flies"); }
        public void swim() { System.out.println("Duck swims"); }
    }

    public static void main(String[] args) {
        Duck d = new Duck();   // create object
        d.fly();               // method from Flyable
        d.swim();              // method from Swimmable
    }
}
