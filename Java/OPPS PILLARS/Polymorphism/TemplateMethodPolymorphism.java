public class TemplateMethodPolymorphism {
    static abstract class Game {
        abstract void start();

        abstract void end();

        final void play() { // fixed order of steps
            start();
            System.out.println("Playing...");
            end();
        }
    }

    static class Cricket extends Game {
        void start() {
            System.out.println("Cricket: toss");
        }

        void end() {
            System.out.println("Cricket: trophy");
        }
    }

    static class Football extends Game {
        void start() {
            System.out.println("Football: kick off");
        }

        void end() {
            System.out.println("Football: final whistle");
        }
    }

    public static void main(String[] args) {
        new Cricket().play();
        new Football().play();
    }
}
