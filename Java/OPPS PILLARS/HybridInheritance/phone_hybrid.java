// Phone example
public class phone_hybrid {
    static class Phone {
        void call() {
            System.out.println("call");
        }
    }

    interface Camera {
        default void click() {
            System.out.println("click");
        }
    }

    interface Gps {
        default void locate() {
            System.out.println("locate");
        }
    }

    static class SmartPhone extends Phone implements Camera, Gps {
    }

    public static void main(String[] args) {
        SmartPhone obj = new SmartPhone();
        obj.call();
        obj.click();
        obj.locate();
    }
}
