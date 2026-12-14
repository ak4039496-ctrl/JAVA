// Program: School Inheritance

class Education {

    void learn() {

        System.out.println("Learning Process");
    }
}

public class School extends Education {

    public static void main(String[] args) {

        School s = new School();

        s.learn();
    }
}