package OOP;
class Vehicle {
    void start() {
        System.out.println("vehicle started");
    }
    void stop() {
        System.out.println("vehicle stopped");
    }
}
class Bike extends Vehicle {
    String name = "pulsar";
    void ride() {
        System.out.println(name + " is riding");
    }
}
public class BikeApp {
    public static void main(String[] args) {
        Bike b = new Bike();
        b.start();
        b.ride();
        b.stop();
    }
}
