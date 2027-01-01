public class BasicMultilevel {
    static class Animal { void eat() { System.out.println("Animal eats"); } }
    static class Dog extends Animal { void bark() { System.out.println("Dog barks"); } }
    static class Puppy extends Dog { void weep() { System.out.println("Puppy weeps"); } }

    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.eat();      // from Animal (grandparent)
        p.bark();     // from Dog (parent)
        p.weep();     // from Puppy
    }
}
