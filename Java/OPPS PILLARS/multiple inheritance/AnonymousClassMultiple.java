public class AnonymousClassMultiple {
    interface Walker {
        void walk();
    }

    interface Talker {
        void talk();
    }

    interface WalkTalk extends Walker, Talker {
    } // anonymous class can implement only one type, so merge them

    public static void main(String[] args) {
        WalkTalk robot = new WalkTalk() { // anonymous class
            public void walk() {
                System.out.println("Robot walks");
            }

            public void talk() {
                System.out.println("Robot talks");
            }
        };
        robot.walk();
        robot.talk();
    }
}
