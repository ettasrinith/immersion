package OOP;

abstract class Shape {
    private final String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Rectangle extends Shape {
    private final double length, width;

    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

class Square extends Shape {
    private final double side;

    Square(double side) {
        super("Square");
        this.side = side;
    }

    @Override
    double area() {
        return side * side;
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Shape s1 = new Rectangle(4, 5);
        System.out.printf("rectangle area: %.2f\n", s1.area());
        Shape s2 = new Square(5);
        System.out.printf("square area: %.2f\n", s2.area());
        Shape s3 = new Circle(2);
        System.out.printf("circle area: %.2f\n", s3.area());
    }
}
