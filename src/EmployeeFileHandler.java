import java.io.*;
import java.util.*;

public class EmployeeFileHandler {

    private static final String FILE_NAME = "employees.txt";

    public static void saveToFile(List<Employee> employees) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Employee emp : employees) {
                writer.write(emp.toCSV());
                writer.newLine();
            }
            System.out.println("✅ Employee data saved to file.");
        } catch (IOException e) {
            System.out.println("❌ Error saving file: " + e.getMessage());
        }
    }

    public static List<Employee> loadFromFile() {
        List<Employee> employees = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                employees.add(Employee.fromCSV(line));
            }
            System.out.println("✅ Employee data loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("⚠ No existing file found. Starting fresh.");
        } catch (IOException e) {
            System.out.println("❌ Error reading file: " + e.getMessage());
        }

        return employees;
    }
}
