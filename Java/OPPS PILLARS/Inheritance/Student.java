// Program: Student Inheritance

class Person {

    void display() {

        System.out.println("Person Details");
    }
}

public class Student extends Person {

    public static void main(String[] args) {

        Student s = new Student();

        s.display();
    }
}