// Program: College Name

public class College {

    // Private variable
    private String collegeName;

    // Setter
    public void setCollegeName(String collegeName) {

        this.collegeName = collegeName;
    }

    // Getter
    public String getCollegeName() {

        return collegeName;
    }

    public static void main(String[] args) {

        College c = new College();

        c.setCollegeName("ABC College");

        System.out.println(c.getCollegeName());
    }
}