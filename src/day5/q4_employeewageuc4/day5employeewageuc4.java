public class day5employeewageuc4 {
    public static void main(String[] args) {
        System.out.println("welcome to employee wage computation program");
        int wageperhour = 20;
        int fulldayhour = 8;
        int parttimehour = 8;
        int x = (int) (Math.random() * 3);
        int workinghours = 0;
        switch (x) {
            case 1:
                workinghours = fulldayhour;
                break;
            case 2:
                workinghours = parttimehour;
                break;
        }
        int dailywage = workinghours * wageperhour;
        System.out.println("daily employee wage: " + dailywage);
    }
}
