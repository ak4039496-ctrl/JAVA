// Child class can also be abstract
public class PartialImplementation {
    static abstract class Device {
        abstract void on();

        abstract void off();
    }

    static abstract class Electronic extends Device {
        void on() {
            System.out.println("ON");
        }
    }

    static class Fan extends Electronic {
        void off() {
            System.out.println("OFF");
        }
    }

    public static void main(String[] args) {
        Device d = new Fan();
        d.on();
        d.off();
    }
}
