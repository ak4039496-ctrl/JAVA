public class DeviceMobileSmartphone {
    static class Device { void powerOn() { System.out.println("Device on"); } }
    static class Mobile extends Device { void call() { System.out.println("Calling..."); } }
    static class Smartphone extends Mobile { void browse() { System.out.println("Browsing internet"); } }

    public static void main(String[] args) {
        Smartphone s = new Smartphone();
        s.powerOn(); s.call(); s.browse();
    }
}
