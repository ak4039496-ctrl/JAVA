public class DefaultMethodOverride {
    interface Logger {
        default void log(String m) { System.out.println("LOG: " + m); }
    }
    interface Auditor {
        default void audit(String m) { System.out.println("AUDIT: " + m); }
    }

    static class Service implements Logger, Auditor {
        @Override
        public void log(String m) {                    // override only one default method
            System.out.println("Service LOG: " + m);
        }
    }

    public static void main(String[] args) {
        Service s = new Service();
        s.log("started");     // overridden version
        s.audit("started");   // inherited default version
    }
}
