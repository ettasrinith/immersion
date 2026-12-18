public class PartTimeWage {
    public static void main(String[] args) {
        int wagePerHour = 20;
        int fullDayHour = 8;
        int partTimeHour = 8;
        int employeeType = (int) (Math.random() * 3);
        int workingHours = 0;

        if (employeeType == 1) {
            workingHours = fullDayHour;
        } else if (employeeType == 2) {
            workingHours = partTimeHour;
        }

        System.out.println("Employee Wage: " + (workingHours * wagePerHour));
    }
}
