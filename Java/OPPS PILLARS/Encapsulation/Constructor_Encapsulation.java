class Student {

    private String name;
    private int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

class Constructor_Encapsulation {
    public static void main(String[] args) {

        Student s = new Student("Rahul", 20);

        System.out.println(s.getName());
        System.out.println(s.getAge());
    }
}