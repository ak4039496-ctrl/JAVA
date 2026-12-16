// Example of hierarchical inheritance.

class NotificationBase {

    void send(String message) {
        System.out.println("Notification: " + message);
    }
}

class EmailNotice extends NotificationBase {

    @Override
    void send(String message) {
        System.out.println("Email: " + message);
    }
}

class TextNotice extends NotificationBase {

    @Override
    void send(String message) {
        System.out.println("Text: " + message);
    }
}

public class ParentReference {

    public static void main(String[] args) {
        NotificationBase first = new EmailNotice();
        NotificationBase second = new TextNotice();
        first.send("Your order is ready.");
        second.send("Your order is ready.");
    }
}
