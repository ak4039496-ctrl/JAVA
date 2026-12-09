public class StudentInfo {

    String name;
    int age;

    StudentInfo(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name + " " + age);
    }

    public static void main(String[] args) {

        StudentInfo s = new StudentInfo("Amit", 20);

        s.display();
    }
}