public class StringVarargs {

    static void show(String... words) {
        for (String word : words) {
            System.out.println(word);
        }
    }

    public static void main(String[] args) {
        show();
        show("Java");
        show("Java", "Python", "C++");
    }
}