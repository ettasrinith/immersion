package OOP;

class AverageCal {
    double average(int a, int b) {
        return (double) (a + b) / 2;
    }

    double average(int a, int b, int c) {
        return (double) (a + b + c) / 3;
    }

    double average(int a, int b, int c, int d) {
        return (double) (a + b + c + d) / 4;
    }
}

public class AverageDemo {
    public static void main(String[] args) {
        AverageCal av = new AverageCal();
        System.out.println("average of 2 numbers: " + av.average(10, 15));
        System.out.println("average of 3 numbers: " + av.average(10, 20, 30));
        System.out.println("average of 4 numbers: " + av.average(10, 20, 30, 40));
    }
}
