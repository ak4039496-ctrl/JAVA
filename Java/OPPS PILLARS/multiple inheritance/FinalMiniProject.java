public class FinalMiniProject {
    interface Camera {
        default String shoot() {
            return "Photo taken";
        }
    }

    interface Player {
        default String play() {
            return "Music playing";
        }
    }

    interface Caller {
        String call(String n);
    }

    static abstract class Device {
        String brand;

        Device(String brand) {
            this.brand = brand;
        }
    }

    // abstract class + three interfaces together
    static class SmartPhone extends Device implements Camera, Player, Caller {
        SmartPhone(String b) {
            super(b);
        }

        public String call(String n) {
            return brand + " calling " + n;
        }
    }

    public static void main(String[] args) {
        SmartPhone p = new SmartPhone("Nova");
        System.out.println(p.shoot());
        System.out.println(p.play());
        System.out.println(p.call("Amit"));
    }
}
