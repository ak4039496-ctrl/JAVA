public class RemoteControlDevices {
    interface Device {
        void turnOn();
    }

    static class Tv implements Device {
        public void turnOn() {
            System.out.println("TV is on");
        }
    }

    static class Ac implements Device {
        public void turnOn() {
            System.out.println("AC is cooling");
        }
    }

    static class Fan implements Device {
        public void turnOn() {
            System.out.println("Fan is spinning");
        }
    }

    // One remote works for every device
    static void press(Device d) {
        d.turnOn();
    }

    public static void main(String[] args) {
        press(new Tv());
        press(new Ac());
        press(new Fan());
    }
}
