// Program: Teacher Details

public class Teacher {

    private String name;

    public void setName(String name) {

        this.name = name;
    }

    public String getName() {

        return name;
    }

    public static void main(String[] args) {

        Teacher t = new Teacher();

        t.setName("Rahul");

        System.out.println(t.getName());
    }
}