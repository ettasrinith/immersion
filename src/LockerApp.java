class Locker {
    private int money;

    public void deposit(int amount) {
        money = money + amount;
    }

    public void withdraw(int amount) {
        if (amount <= money) {
            money = money - amount;
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void widthdraw(int amount) {
        withdraw(amount);
    }

    public int checkBalance() {
        return money;
    }
}

public class LockerApp {
    public static void main(String[] args) {
        Locker l = new Locker();

        System.out.println("Balance before deposit " + l.checkBalance());

        l.deposit(5000);
        System.out.println("Balance After deposit " + l.checkBalance());

        l.withdraw(500);
        System.out.println("Final balance " + l.checkBalance());
    }
}
