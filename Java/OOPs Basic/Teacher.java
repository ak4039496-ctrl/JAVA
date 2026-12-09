public class Teacher {

    String name;

    Teacher(String name) {
        this.name = name;
    }

    void show() {
        System.out.println(name);
    }

    public static void main(String[] args) {

        Teacher t = new Teacher("Rahul");

        t.show();
    }
}