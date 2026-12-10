class Student {

    private int age;

    public void setAge(int age) {

        if (age >= 18 && age <= 60) {
            this.age = age;
        } else {
            System.out.println("Invalid Age");
        }
    }

    public int getAge() {
        return age;
    }
}

class Validation {
    public static void main(String[] args) {

        Student s = new Student();

        s.setAge(20);
        System.out.println(s.getAge());

        s.setAge(10);
    }
}