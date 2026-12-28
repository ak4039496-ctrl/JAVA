// Private method (Java 9)
public class PrivateMethod {
    interface Logger {
        default void info(String m) {
            print("INFO", m);
        }

        default void error(String m) {
            print("ERROR", m);
        }

        private void print(String level, String m) {
            System.out.println(level + ": " + m);
        }
    }

    static class App implements Logger {
    }

    public static void main(String[] args) {
        App app = new App();
        app.info("Started");
        app.error("Failed");
    }
}
