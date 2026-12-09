// Program: Book Title

public class Book {

    // Private title
    private String title;

    // Set title
    public void setTitle(String title) {

        this.title = title;
    }

    // Get title
    public String getTitle() {

        return title;
    }

    public static void main(String[] args) {

        Book b = new Book();

        b.setTitle("Java Programming");

        System.out.println(b.getTitle());
    }
}