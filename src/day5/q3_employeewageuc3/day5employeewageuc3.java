public class day5employeewageuc3 {
    public static void main(String[] args) {
        System.out.println("welcome to employee wage computation program");
        int wageperhour = 20;
        int fulldayhour = 8;
        int parttimehour = 8;
        int x = (int) (Math.random() * 3);
        int workinghours = 0;
        if (x == 1) {
            workinghours = fulldayhour;
            System.out.println("employee is present for full time");
        } else if (x == 2) {
            workinghours = parttimehour;
            System.out.println("employee is present for part time");
        } else {
            System.out.println("employee is absent");
        }
        int dailywage = workinghours * wageperhour;
        System.out.println("daily employee wage: " + dailywage);
    }
}
