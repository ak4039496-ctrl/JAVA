// One class, many interfaces
public class MultipleInheritance {
    interface Camera {
        void photo();
    }

    interface Music {
        void play();
    }

    static class Phone implements Camera, Music {
        public void photo() {
            System.out.println("Photo clicked");
        }

        public void play() {
            System.out.println("Song playing");
        }
    }

    public static void main(String[] args) {
        Phone p = new Phone();
        p.photo();
        p.play();
    }
}
