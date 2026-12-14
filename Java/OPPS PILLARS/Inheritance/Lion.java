// Program: Lion Inheritance

class Animal {

    void hunt() {

        System.out.println("Animal Hunting");
    }
}

public class Lion extends Animal {

    public static void main(String[] args) {

        Lion l = new Lion();

        l.hunt();
    }
}