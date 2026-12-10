class Student {

    private String name;
    private int marks;

    public void setData(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public void display() {
        System.out.println(name + " " + marks);
    }
}

class Multiple_Objects {
    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();

        s1.setData("Rahul", 80);
        s2.setData("Amit", 90);

        s1.display();
        s2.display();
    }
}