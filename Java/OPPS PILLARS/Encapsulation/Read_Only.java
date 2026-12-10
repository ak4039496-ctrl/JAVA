
class Employee {

    private String company = "Google";

    public String getCompany() {
        return company;
    }
}

class Read_Only {
    public static void main(String[] args) {

        Employee e = new Employee();

        System.out.println(e.getCompany());
    }
}