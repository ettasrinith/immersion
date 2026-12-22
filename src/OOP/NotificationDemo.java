package OOP;

class Notification {
    protected String recipient;

    Notification(String recipient) {
        this.recipient = recipient;
    }

    void send(String message) {
        System.out.println("sending " + message + " to: " + recipient);
    }
}

public class NotificationDemo {
    public static void main(String[] args) {
        Notification n1 = new Notification("john");
        n1.send("welcome message");
        Notification n2 = new Notification("mary");
        n2.send("meeting reminder");
    }
}
