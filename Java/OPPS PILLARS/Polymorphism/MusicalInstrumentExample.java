public class MusicalInstrumentExample {
    static class Instrument {
        void play() {
            System.out.println("Playing instrument");
        }
    }

    static class Guitar extends Instrument {
        void play() {
            System.out.println("Strumming guitar");
        }
    }

    static class Piano extends Instrument {
        void play() {
            System.out.println("Pressing piano keys");
        }
    }

    static class Drum extends Instrument {
        void play() {
            System.out.println("Beating drum");
        }
    }

    public static void main(String[] args) {
        Instrument[] band = { new Guitar(), new Piano(), new Drum() };
        for (Instrument i : band)
            i.play();
    }
}
