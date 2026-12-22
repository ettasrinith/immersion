public class day5employeewageuc7 {
    static final int wageperhour = 20;
    static final int fulldayhour = 8;
    static final int parttimehour = 8;
    static final int numofworkingdays = 20;
    static final int maxhourspermonth = 100;

    static int computeemployeewage() {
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
        System.out.println("total wage: " + computeemployeewage());
    }
}
