public class DelegationPattern {
    interface Walker {
        void walk();
    }

    interface Talker {
        void talk();
    }

    static class WalkImpl implements Walker {
        public void walk() {
            System.out.println("Walking");
        }
    }

    static class TalkImpl implements Talker {
        public void talk() {
            System.out.println("Talking");
        }
    }

    // Robot reuses two classes by forwarding calls
    static class Robot implements Walker, Talker {
        private final Walker w = new WalkImpl();
        private final Talker t = new TalkImpl();

        public void walk() {
            w.walk();
        } // delegate

        public void talk() {
            t.talk();
        } // delegate
    }

    public static void main(String[] args) {
        Robot r = new Robot();
        r.walk();
        r.talk();
    }
}
