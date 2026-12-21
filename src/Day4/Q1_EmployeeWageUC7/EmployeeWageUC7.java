public class EmployeeWageUC7 {
    static final int wagePerHour = 20;
    static final int fullDayHour = 8;
    static final int partTimeHour = 8;
    static final int maxWorkingDays = 20;
    static final int maxWorkingHours = 100;

    static int computeEmployeeWage() {
        int totalDays = 0;
        int totalHours = 0;

        while (totalDays < maxWorkingDays && totalHours < maxWorkingHours) {
            int employeeType = (int) (Math.random() * 3);
            int workingHours = 0;

            switch (employeeType) {
                case 1:
                    workingHours = fullDayHour;
                    break;
                case 2:
                    workingHours = partTimeHour;
                    break;
            }

            if (totalHours + workingHours > maxWorkingHours) {
                workingHours = maxWorkingHours - totalHours;
            }

            totalHours += workingHours;
            totalDays++;
        }

        return totalHours * wagePerHour;
    }

    public static void main(String[] args) {
        System.out.println("welcome to employee wage computation program");
        System.out.println("total wage: " + computeEmployeeWage());
    }
}
