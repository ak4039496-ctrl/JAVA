public class CompositionAlternative {
    static class Engine {
        void start() {
            System.out.println("Engine on");
        }
    }

    static class Radio {
        void play() {
            System.out.println("Radio playing");
        }
    }

    // "Has-a" relation instead of "is-a"
    static class Car {
        private Engine engine = new Engine(); // part 1
        private Radio radio = new Radio(); // part 2

        void go() {
            engine.start();
            radio.play();
        }
    }

    public static void main(String[] args) {
        new Car().go();
    }
}
