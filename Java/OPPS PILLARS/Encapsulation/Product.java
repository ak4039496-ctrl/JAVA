// Program: Product Price

public class Product {

    // Private price
    private int price;

    // Set price
    public void setPrice(int price) {

        this.price = price;
    }

    // Get price
    public int getPrice() {

        return price;
    }

    public static void main(String[] args) {

        Product p = new Product();

        p.setPrice(1500);

        System.out.println("Price = " + p.getPrice());
    }
}