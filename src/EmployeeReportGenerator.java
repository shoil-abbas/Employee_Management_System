import java.util.*;
import java.util.stream.Collectors;

public class EmployeeReportGenerator {

    public static void generateSalaryReport(List<Employee> employees) {

        if (employees.isEmpty()) {
            System.out.println("No employees available.");
            return;
        }

        double totalSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .sum();

        double averageSalary = totalSalary / employees.size();

        Employee highest = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .get();

        Employee lowest = employees.stream()
                .min(Comparator.comparingDouble(Employee::getSalary))
                .get();

        System.out.println("\n💰 SALARY STATISTICS:");
        System.out.println("• Total Employees: " + employees.size());
        System.out.printf("• Total Salary: ₹%,.2f\n", totalSalary);
        System.out.printf("• Average Salary: ₹%,.2f\n", averageSalary);
        System.out.printf("• Highest Salary: ₹%,.2f (%s)\n",
                highest.getSalary(), highest.getName());
        System.out.printf("• Lowest Salary: ₹%,.2f (%s)\n",
                lowest.getSalary(), lowest.getName());

        // Department Summary
        System.out.println("\n🏢 DEPARTMENT SUMMARY:");

        Map<String, List<Employee>> deptMap =
                employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));

        for (String dept : deptMap.keySet()) {
            List<Employee> deptEmployees = deptMap.get(dept);
            double avg = deptEmployees.stream()
                    .mapToDouble(Employee::getSalary)
                    .average().orElse(0);

            System.out.printf("• %s: %d employees, Average: ₹%,.2f\n",
                    dept, deptEmployees.size(), avg);
        }
    }
}
