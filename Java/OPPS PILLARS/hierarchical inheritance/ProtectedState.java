class Product {

    protected String name;
    protected double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    double getPrice() {
        return price;
    }
}

class BookProduct extends Product {

    BookProduct(String name, double price) {
        super(name, price);
    }

    void showBook() {
        System.out.println("Book: " + name + " costs " + getPrice());
    }
}

class ToyProduct extends Product {

    ToyProduct(String name, double price) {
        super(name, price);
    }

    void showToy() {
        System.out.println("Toy: " + name + " costs " + getPrice());
    }
}

public class ProtectedState {

    public static void main(String[] args) {
        BookProduct book = new BookProduct("Story Book", 8.99);
        ToyProduct toy = new ToyProduct("Puzzle", 12.50);
        book.showBook();
        toy.showToy();
    }
}
