// Program: Laptop Brand

public class Laptop {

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

        Laptop l = new Laptop();

        l.setBrand("HP");

        System.out.println(l.getBrand());
    }
}