// Interface polymorphism
public class Polymorphism {
    interface Notification {
        void send();
    }

    static class Email implements Notification {
        public void send() {
            System.out.println("Email sent");
        }
    }

    static class Sms implements Notification {
        public void send() {
            System.out.println("SMS sent");
        }
    }

    public static void main(String[] args) {
        Notification[] list = { new Email(), new Sms() };
        for (Notification n : list) {
            n.send();
        }
    }
}
