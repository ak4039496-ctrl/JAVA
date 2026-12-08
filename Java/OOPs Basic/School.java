public class School {

    static String schoolName = "DAV School";

    void display() {
        System.out.println(schoolName);
    }
    

    public static void main(String[] args) {

        School s = new School();

        s.display();
    }
}