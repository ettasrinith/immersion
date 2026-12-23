package Day7_LiveClass;

interface PaymentMethod {
    boolean pay(double amount);
}

class UpiPayment implements PaymentMethod {
    private final String upiId;

    UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    public boolean pay(double amount) {
        System.out.println("Paid Rs " + amount + " via Upi" + " with Upi Id" + upiId);
        return true;
    }
}

class CardPayment implements PaymentMethod {
    private final String lastFourDigits;

    CardPayment(String lastFourDigits) {
        this.lastFourDigits = lastFourDigits;
    }

    public boolean pay(double amount) {
        System.out.println("Paid Rs " + amount + " via Card" + " with card ending with Id" + lastFourDigits);
        return true;
    }
}

public class PaymentDemo {
    public static void main(String[] args) {
        PaymentMethod p1 = new UpiPayment("john@upi");
        p1.pay(500);
        PaymentMethod p2 = new CardPayment("1234");
        p2.pay(1000);
    }
}
