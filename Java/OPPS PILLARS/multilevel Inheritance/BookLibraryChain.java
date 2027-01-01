public class BookLibraryChain {
    static class Book { String title = "Learn Java"; }
    static class TextBook extends Book { String subject = "Programming"; }
    static class ScienceBook extends TextBook { String branch = "Computer Science"; }

    public static void main(String[] args) {
        ScienceBook b = new ScienceBook();
        System.out.println(b.title + " | " + b.subject + " | " + b.branch);
    }
}
