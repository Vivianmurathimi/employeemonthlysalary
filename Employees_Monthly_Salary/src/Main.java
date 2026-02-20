import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Map<String, Employee> employees = DataLoader.loadEmployees("Workers.csv");

        List<String> attendanceFiles = Arrays.asList("Site_1.csv", "Site_2.csv", "Site_3.csv");
        List<Attendance> allAttendances = new ArrayList<>();
        for (String file : attendanceFiles)
            allAttendances.addAll(DataLoader.loadAttendance(file));

        Map<String, Map<String, Integer>> employeeDayHours = new HashMap<>();
        for (Attendance record : allAttendances) {
            employeeDayHours
                    .computeIfAbsent(record.workerId, k -> new HashMap<>())
                    .merge(record.dayId, record.hoursWorked, Integer::sum);
        }

        for (String empId : employeeDayHours.keySet()) {
            Employee emp = employees.get(empId);
            if (emp == null) continue;
            int mandatory = emp.mandatoryDailyHours;
            for (int totalOnDay : employeeDayHours.get(empId).values()) {
                if (totalOnDay >= mandatory) {
                    emp.completedMandatoryHours += mandatory;
                    emp.overtimeHours += (totalOnDay - mandatory);
                } else {
                    emp.completedMandatoryHours += totalOnDay;
                    emp.uncompletedMandatoryHours += (mandatory - totalOnDay);
                }
            }
        }

        // 1. Salaries in alphabetical order
        System.out.println(" Employee Salaries By Name");
        employees.values().stream()
                .sorted(Comparator.comparing(e -> e.name))
                .forEach(e -> System.out.printf("%s (%s): %d HUF\n", e.name, e.id, e.calculateSalary()));

        // 2. List by descending uncompleted hours
        System.out.println("\n Uncompleted Mandatory Hours (Descending) ");
        employees.values().stream()
                .sorted((a, b) -> Integer.compare(b.uncompletedMandatoryHours, a.uncompletedMandatoryHours))
                .forEach(e -> System.out.printf("%s (%s): %d hours missed\n", e.name, e.id, e.uncompletedMandatoryHours));

        // 3. Totals
        int totalBase = 0;
        int totalOvertime = 0;
        int totalLoss = 0;
        for (Employee e : employees.values()) {
            totalBase += e.calculateBase();
            totalOvertime += e.calculateOvertimePay();
            totalLoss += e.calculateLoss();
        }

        System.out.println("\n Company Totals ");
        System.out.printf("Total Paid In Salaries (base): %d HUF\n", totalBase);
        System.out.printf("Total Paid For Overtime: %d HUF\n", totalOvertime);
        System.out.printf("Total Loss Due to Uncompleted Mandatory Hours: %d HUF\n", totalLoss);
    }
}
