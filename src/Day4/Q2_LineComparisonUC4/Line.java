class Line implements Comparable<Line> {
    Point point1;
    Point point2;

    Line(Point point1, Point point2) {
        this.point1 = point1;
        this.point2 = point2;
    }

    double length() {
        double dx = point2.x - point1.x;
        double dy = point2.y - point1.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public boolean equals(Object obj) {
        Line other = (Line) obj;
        Double length1 = length();
        Double length2 = other.length();
        return length1.equals(length2);
    }

    @Override
    public int compareTo(Line other) {
        Double length1 = length();
        Double length2 = other.length();
        return length1.compareTo(length2);
    }
}
