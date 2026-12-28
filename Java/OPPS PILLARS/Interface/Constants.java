// Variables are public static final
public class Constants {
    interface Config {
        int MAX = 100;
    }

    public static void main(String[] args) {
        System.out.println(Config.MAX);
    }
}
