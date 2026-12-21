public class LineComparisonApp {
    public static void main(String[] args) {
        Point point1 = new Point(1, 2);
        Point point2 = new Point(4, 6);
        Point point3 = new Point(2, 3);
        Point point4 = new Point(6, 8);

        Line line1 = new Line(point1, point2);
        Line line2 = new Line(point3, point4);

        System.out.println("welcome to line comparison computation program");
        System.out.println("line 1 length: " + line1.length());
        System.out.println("line 2 length: " + line2.length());
        System.out.println("both lines are equal: " + line1.equals(line2));

        int result = line1.compareTo(line2);

        if (result == 0) {
            System.out.println("both lines are equal");
        } else if (result > 0) {
            System.out.println("line 1 is greater than line 2");
        } else {
            System.out.println("line 1 is less than line 2");
        }
    }
}
