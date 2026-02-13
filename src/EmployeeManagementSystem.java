import java.time.LocalDate;
import java.util.*;

public class EmployeeManagementSystem {

    private static List<Employee> employees = new ArrayList<>();
    private static Map<String, Employee> employeeMap = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        employees = EmployeeFileHandler.loadFromFile();
        rebuildMap();

        while (true) {
            System.out.println("\n=== EMPLOYEE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add New Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Generate Reports");
            System.out.println("7. Save to File");
            System.out.println("8. Load from File");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> addEmployee();
                    case 2 -> viewEmployees();
                    case 3 -> searchEmployee();
                    case 4 -> updateEmployee();
                    case 5 -> deleteEmployee();
                    case 6 -> EmployeeReportGenerator.generateSalaryReport(employees);
                    case 7 -> EmployeeFileHandler.saveToFile(employees);
                    case 8 -> {
                        employees = EmployeeFileHandler.loadFromFile();
                        rebuildMap();
                    }
                    case 9 -> {
                        EmployeeFileHandler.saveToFile(employees);
                        System.out.println("Exiting... Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number!");
            }
        }
    }

    private static void rebuildMap() {
        employeeMap.clear();
        for (Employee emp : employees) {
            employeeMap.put(emp.getId(), emp);
        }
    }

    private static void addEmployee() {
        try {
            System.out.print("Enter Employee ID: ");
            String id = scanner.nextLine();

            if (employeeMap.containsKey(id)) {
                System.out.println("Employee ID already exists!");
                return;
            }

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Department: ");
            String dept = scanner.nextLine();

            System.out.print("Enter Position: ");
            String position = scanner.nextLine();

            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(scanner.nextLine());

            Employee emp = new Employee(id, name, dept, position,
                    salary, LocalDate.now());

            employees.add(emp);
            employeeMap.put(id, emp);

            System.out.println("✅ Employee added successfully!");

        } catch (Exception e) {
            System.out.println("❌ Error adding employee: " + e.getMessage());
        }
    }

    private static void viewEmployees() {

    if (employees.isEmpty()) {
        System.out.println("No employees found.");
        return;
    }

    System.out.println("\n=== ALL EMPLOYEES ===");

    System.out.printf("%-10s %-20s %-15s %-15s %-12s %-12s\n",
            "ID", "Name", "Department", "Position", "Salary", "Join Date");

    System.out.println("------------------------------------------------------------------------------------------");

    for (Employee emp : employees) {
        System.out.printf("%-10s %-20s %-15s %-15s ₹%-11.2f %-12s\n",
                emp.getId(),
                emp.getName(),
                emp.getDepartment(),
                emp.getPosition(),
                emp.getSalary(),
                emp.getJoinDate());
    }
}


    private static void searchEmployee() {

        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Department");

        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
            case 1 -> {
                System.out.print("Enter ID: ");
                String id = scanner.nextLine();
                Employee emp = employeeMap.get(id);
                System.out.println(emp != null ? emp : "Not found.");
            }
            case 2 -> {
                System.out.print("Enter Name: ");
                String name = scanner.nextLine().toLowerCase();
                employees.stream()
                        .filter(e -> e.getName().toLowerCase().contains(name))
                        .forEach(System.out::println);
            }
            case 3 -> {
                System.out.print("Enter Department: ");
                String dept = scanner.nextLine().toLowerCase();
                employees.stream()
                        .filter(e -> e.getDepartment().toLowerCase().contains(dept))
                        .forEach(System.out::println);
            }
        }
    }

    private static void updateEmployee() {
        System.out.print("Enter Employee ID to update: ");
        String id = scanner.nextLine();

        Employee emp = employeeMap.get(id);

        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.print("Enter New Salary: ");
        emp.setSalary(Double.parseDouble(scanner.nextLine()));

        System.out.println("✅ Employee updated successfully!");
    }

    private static void deleteEmployee() {
        System.out.print("Enter Employee ID to delete: ");
        String id = scanner.nextLine();

        Employee emp = employeeMap.remove(id);

        if (emp != null) {
            employees.remove(emp);
            System.out.println("✅ Employee deleted successfully!");
        } else {
            System.out.println("Employee not found.");
        }
    }
}
