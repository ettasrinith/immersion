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

class EmailNotification extends Notification {
    EmailNotification(String recipient) {
        super(recipient);
    }

    void send(String message) {
        System.out.println("Sending email to " + recipient + ": " + message);
    }
}

class WhatsappNotification extends Notification {
    WhatsappNotification(String recipient) {
        super(recipient);
    }

    void send(String message) {
        System.out.println("Sending whatsapp message to " + recipient + ": " + message);
    }
}

class SmsNotification extends Notification {
    SmsNotification(String recipient) {
        super(recipient);
    }

    void send(String message) {
        System.out.println("Sending sms to " + recipient + ": " + message);
    }
}

public class NotificationDemo {
    public static void main(String[] args) {
        Notification[] channels = {
            new EmailNotification("krishna@gmail.com"),
            new WhatsappNotification("91 9013344467"),
            new SmsNotification("91 9013344467")
        };
        for (Notification n : channels) {
            n.send("Your order is out for delivery");
            n.send("Thank you for shopping");
        }
    }
}
