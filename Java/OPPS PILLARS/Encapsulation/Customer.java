// Program: Customer ID

public class Customer {

    private int id;

    public void setId(int id) {

        this.id = id;
    }

    public int getId() {

        return id;
    }

    public static void main(String[] args) {

        Customer c = new Customer();

        c.setId(101);

        System.out.println(c.getId());
    }
}