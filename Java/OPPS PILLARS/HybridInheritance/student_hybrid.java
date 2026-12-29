// Student example
public class student_hybrid {
    static class Student {
        void study() {
            System.out.println("study");
        }
    }

    interface Player {
        default void play() {
            System.out.println("play");
        }
    }

    interface Singer {
        default void sing() {
            System.out.println("sing");
        }
    }

    static class AllRounder extends Student implements Player, Singer {
    }

    public static void main(String[] args) {
        AllRounder obj = new AllRounder();
        obj.study();
        obj.play();
        obj.sing();
    }
}
