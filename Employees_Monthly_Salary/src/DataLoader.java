import java.util.*;
import java.io.*;

public class DataLoader {
    public static Map<String, Employee> loadEmployees(String filename) throws IOException {
        Map<String, Employee> employees = new HashMap<>();
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        reader.readLine();
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",", -1);
            String id = parts[0].trim();
            String name = parts[1].trim();
            String position = parts[2].trim();
            int mandatoryHours = Integer.parseInt(parts[3].trim());
            if (position.equals("intellectual")) {
                int baseSalary = Integer.parseInt(parts[4].trim());
                int overtimeAllowance = Integer.parseInt(parts[5].replace("%", "").trim());
                employees.put(id, new IntellectualEmployee(id, name, mandatoryHours, baseSalary, overtimeAllowance));
            } else {
                int hourlyWage = Integer.parseInt(parts[4].trim());
                double overtimeAllow = Double.parseDouble(parts[5].replace("%", "").trim()) / 100.0;
                employees.put(id, new ManualWorker(id, name, mandatoryHours, hourlyWage, overtimeAllow));
            }
        }
        reader.close();
        return employees;
    }

    public static List<Attendance> loadAttendance(String filename) throws IOException {
        List<Attendance> attendanceList = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        reader.readLine();
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",", -1);
            attendanceList.add(new Attendance(parts[0].trim(), parts[1].trim(), Integer.parseInt(parts[2].trim())));
        }
        reader.close();
        return attendanceList;
    }
}
