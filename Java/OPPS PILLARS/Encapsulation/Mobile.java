// Program: Mobile Brand

public class Mobile {

    // Private variable
    private String brand;

    // Set brand
    public void setBrand(String brand) {

        this.brand = brand;
    }

    // Get brand
    public String getBrand() {

        return brand;
    }

    public static void main(String[] args) {

        Mobile m = new Mobile();

        m.setBrand("Samsung");

        System.out.println(m.getBrand());
    }
}