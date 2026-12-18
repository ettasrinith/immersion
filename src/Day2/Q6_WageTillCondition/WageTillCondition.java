public class WageTillCondition {
    public static void main(String[] args) {
        int wagePerHour = 20;
        int fullDayHour = 8;
        int maxWorkingDays = 20;
        int maxWorkingHours = 100;
        int totalDays = 0;
        int totalHours = 0;

        while (totalDays < maxWorkingDays && totalHours < maxWorkingHours) {
            totalHours += Math.min(fullDayHour, maxWorkingHours - totalHours);
            totalDays++;
        }

        System.out.println("Total Days: " + totalDays);
        System.out.println("Total Hours: " + totalHours);
        System.out.println("Total Wage: " + (totalHours * wagePerHour));
    }
}
