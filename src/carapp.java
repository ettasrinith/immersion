class car {
    private int speed;

    void accelerate(int s) {
        speed = speed + s;
        if (speed > 180) {
            speed = 180;
        }
    }

    void brake(int s) {
        speed = speed - s;
        if (speed < 0) {
            System.out.println("speed less than 0");
            speed = 0;
        }
    }

    int getspeed() {
        return speed;
    }
}

public class carapp {
    public static void main(String[] args) {
        car c1 = new car();
        c1.accelerate(60);
        System.out.println("speed: " + c1.getspeed());
        c1.brake(20);
        System.out.println("speed: " + c1.getspeed());
        c1.brake(50);
        System.out.println("speed: " + c1.getspeed());
    }
}
