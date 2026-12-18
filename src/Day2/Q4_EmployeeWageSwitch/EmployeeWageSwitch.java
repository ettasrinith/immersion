public class EmployeeWageSwitch {
    public static void main(String[] args) {
        int wagePerHour = 20;
        int fullDayHour = 8;
        int partTimeHour = 8;
        int employeeType = (int) (Math.random() * 3);
        int workingHours;

        switch (employeeType) {
            case 1:
                workingHours = fullDayHour;
                break;
            case 2:
                workingHours = partTimeHour;
                break;
            default:
                workingHours = 0;
        }

        System.out.println("Employee Wage: " + (workingHours * wagePerHour));
    }
}
