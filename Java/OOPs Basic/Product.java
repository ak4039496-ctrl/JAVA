public class Product {

    String name = "Laptop";

    void display() {
        System.out.println(name);
    }

    public static void main(String[] args) {

        Product p = new Product();

        p.display();
    }
}