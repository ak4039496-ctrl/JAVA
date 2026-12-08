// 'this' Keyword

public class Mobile {

    String name;

    Mobile(String name) {
        this.name = name;
        
    }

    void display() {
        System.out.println(name);
    }

    public static void main(String[] args) {

        Mobile m = new Mobile("Samsung");

        m.display();
    }
}