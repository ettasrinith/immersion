public class day5employeewageuc2 {
    public static void main(String[] args) {
        System.out.println("welcome to employee wage computation program");
        int wageperhour = 20;
        int fulldayhour = 8;
        int empcheck = (int) (Math.random() * 2);
        int dailywage = 0;
        if (empcheck == 1) {
            dailywage = wageperhour * fulldayhour;
        }
        System.out.println("daily employee wage: " + dailywage);
    }
}
