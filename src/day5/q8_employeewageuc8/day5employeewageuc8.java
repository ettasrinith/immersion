public class day5employeewageuc8 {
    static int computeemployeewage(int wageperhour, int numofworkingdays, int maxhourspermonth) {
        int fulldayhour = 8;
        int parttimehour = 8;
        int totaldays = 0;
        int totalhours = 0;
        while (totaldays < numofworkingdays && totalhours < maxhourspermonth) {
            int emptype = (int) (Math.random() * 3);
            int workinghours = 0;
            switch (emptype) {
                case 1:
                    workinghours = fulldayhour;
                    break;
                case 2:
                    workinghours = parttimehour;
                    break;
            }
            if (totalhours + workinghours > maxhourspermonth) {
                workinghours = maxhourspermonth - totalhours;
            }
            totalhours += workinghours;
            totaldays++;
        }
        return totalhours * wageperhour;
    }

    public static void main(String[] args) {
        System.out.println("welcome to employee wage computation program");
        System.out.println("abc company total wage: " + computeemployeewage(20, 20, 100));
        System.out.println("xyz company total wage: " + computeemployeewage(25, 22, 110));
        System.out.println("pqr company total wage: " + computeemployeewage(30, 24, 120));
    }
}
