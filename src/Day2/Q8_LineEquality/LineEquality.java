public class LineEquality {
    public static void main(String[] args) {
        int x1 = 1, y1 = 2, x2 = 4, y2 = 6;
        int x3 = 2, y3 = 3, x4 = 5, y4 = 7;

        Double length1 = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        Double length2 = Math.sqrt(Math.pow(x4 - x3, 2) + Math.pow(y4 - y3, 2));

        System.out.println("Line 1 Length: " + length1);
        System.out.println("Line 2 Length: " + length2);
        System.out.println("Lines are equal: " + length1.equals(length2));
    }
}
