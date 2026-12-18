public class LineLength {
    public static void main(String[] args) {
        int x1 = 1;
        int y1 = 2;
        int x2 = 4;
        int y2 = 6;

        double length = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));

        System.out.println("Length of Line: " + length);
    }
}
