package OOP;

class AreaCal {
    int area(int side) {
        return side * side;
    }

    int area(int length, int breadth) {
        return length * breadth;
    }

    double area(double radius) {
        return 3.14 * radius * radius;
    }
}

public class AreaDemo {
    public static void main(String[] args) {
        AreaCal a = new AreaCal();
        System.out.println("area of square: " + a.area(5));
        System.out.println("area of rectangle: " + a.area(4, 6));
        System.out.println("area of circle: " + a.area(2.5));
    }
}
