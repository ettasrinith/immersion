public class day5employeewageuc5 {
    public static void main(String[] args) {
        System.out.println("welcome to employee wage computation program");
        int wageperhour = 20;
        int fulldayhour = 8;
        int parttimehour = 8;
        int numofworkingdays = 20;
        int totalwage = 0;
        for (int day = 1; day <= numofworkingdays; day++) {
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
            totalwage += workinghours * wageperhour;
        }
        System.out.println("total wage for month: " + totalwage);
    }
}
