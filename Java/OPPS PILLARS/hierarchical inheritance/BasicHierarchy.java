
class AnimalBase {

    void eat() {
        System.out.println("The animal is eating.");
    }
}

class DogChild extends AnimalBase {

    void bark() {
        System.out.println("The dog barks.");
    }
}

class CatChild extends AnimalBase {

    void meow() {
        System.out.println("The cat meows.");
    }
}

public class BasicHierarchy {

    public static void main(String[] args) {
        DogChild dog = new DogChild();
        CatChild cat = new CatChild();
        dog.eat();
        dog.bark();
        cat.eat();
        cat.meow();
    }
}
