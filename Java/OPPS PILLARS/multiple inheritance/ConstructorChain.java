class BaseDevice {
    BaseDevice() { System.out.println("1. BaseDevice constructor"); }
}
class Phone extends BaseDevice {
    Phone() { System.out.println("2. Phone constructor"); }
}
class SmartPhone extends Phone {
    SmartPhone() { System.out.println("3. SmartPhone constructor"); }
}
public class ConstructorChain {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();
        System.out.println("Object is ready.");
    }
}
