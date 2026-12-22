public class day5employeewageuc6 {
    public static void main(String[] args) {
        System.out.println("welcome to employee wage computation program");
        int wageperhour = 20;
        int fulldayhour = 8;
        int parttimehour = 8;
        int numofworkingdays = 20;
        int maxhourspermonth = 100;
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
        int totalwage = totalhours * wageperhour;
        System.out.println("total working days: " + totaldays);
        System.out.println("total working hours: " + totalhours);
        System.out.println("total wage: " + totalwage);
    }
}
