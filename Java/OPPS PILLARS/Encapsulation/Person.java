// Program: Person Age

public class Person {

    // Private age
    private int age;

    // Set age
    public void setAge(int age) {

        this.age = age;
    }

    // Get age
    public int getAge() {

        return age;
    }

    public static void main(String[] args) {

        Person p = new Person();

        p.setAge(21);

        System.out.println("Age = " + p.getAge());
    }
}