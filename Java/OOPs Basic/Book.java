// Constructor Initialization

public class Book {

    String title;

    Book(String title) {
        this.title = title;
    }

    void show() {
        System.out.println(title);
    }

    public static void main(String[] args) {

        Book b = new Book("Java");

        b.show();
    }
}