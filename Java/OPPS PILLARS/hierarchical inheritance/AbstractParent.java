abstract class Appliance {
    abstract void turnOn();
    void plugIn() { System.out.println("Appliance is plugged in."); }
}
class Fan extends Appliance {
    @Override void turnOn() { System.out.println("Fan blades start spinning."); }
}
class Lamp extends Appliance {
    @Override void turnOn() { System.out.println("Lamp light turns on."); }
}
public class AbstractParent {
    public static void main(String[] args) {
        Fan fan = new Fan();
        Lamp lamp = new Lamp();
        fan.plugIn();
        fan.turnOn();
        lamp.plugIn();
        lamp.turnOn();
    }
}
