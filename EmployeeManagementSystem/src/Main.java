import java.util.List;
import java.util.Scanner;

/**
 * Main.java
 *
 * Task 4 - Employee Management System
 * Auspify Software Development Internship
 *
 * Console app for managing employee records: add, update, delete,
 * search by name/department, and a department-wise report.
 *
 * Layers:
 *   Employee        -> model
 *   EmployeeService -> logic
 *   Main            -> menu / input handling
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeService service = new EmployeeService();

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("     EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("====================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> updateEmployee();
                case 3 -> deleteEmployee();
                case 4 -> viewAllEmployees();
                case 5 -> searchEmployees();
                case 6 -> viewDepartmentReport();
                case 7 -> {
                    System.out.println("Exiting... Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice, try again.\n");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Add Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Delete Employee");
        System.out.println("4. View All Employees");
        System.out.println("5. Search Employees");
        System.out.println("6. Department Report");
        System.out.println("7. Exit");
    }

    private static void addEmployee() {
        System.out.println("\n-- Add New Employee --");
        String name = readLine("Name: ");
        String dept = readLine("Department: ");
        String designation = readLine("Designation: ");
        double salary = readDouble("Salary: ");

        Employee emp = service.addEmployee(name, dept, designation, salary);
        System.out.println("Employee added! ID: " + emp.getEmployeeId());
    }

    private static void updateEmployee() {
        System.out.println("\n-- Update Employee --");
        int id = readInt("Enter Employee ID to update: ");

        if (service.findById(id) == null) {
            System.out.println("No employee found with ID " + id);
            return;
        }

        String name = readLine("New Name: ");
        String dept = readLine("New Department: ");
        String designation = readLine("New Designation: ");
        double salary = readDouble("New Salary: ");

        boolean success = service.updateEmployee(id, name, dept, designation, salary);
        System.out.println(success ? "Employee updated successfully!" : "Update failed.");
    }

    private static void deleteEmployee() {
        System.out.println("\n-- Delete Employee --");
        int id = readInt("Enter Employee ID to delete: ");
        boolean removed = service.deleteEmployee(id);
        System.out.println(removed ? "Employee deleted." : "No employee found with that ID.");
    }

    private static void viewAllEmployees() {
        System.out.println("\n-- All Employees --");
        if (service.isEmpty()) {
            System.out.println("No employee records yet.");
            return;
        }
        printTableHeader();
        for (Employee e : service.getAllEmployees()) {
            System.out.println(e);
        }
    }

    private static void searchEmployees() {
        System.out.println("\n-- Search Employees --");
        System.out.println("1. Search by name");
        System.out.println("2. Search by department");
        int option = readInt("Choose an option: ");

        List<Employee> results;
        if (option == 1) {
            String keyword = readLine("Enter name (or part of it): ");
            results = service.searchByName(keyword);
        } else if (option == 2) {
            String dept = readLine("Enter department: ");
            results = service.searchByDepartment(dept);
        } else {
            System.out.println("Invalid option.");
            return;
        }

        if (results.isEmpty()) {
            System.out.println("No matching employees found.");
            return;
        }
        printTableHeader();
        for (Employee e : results) {
            System.out.println(e);
        }
    }

    private static void viewDepartmentReport() {
        System.out.println("\n-- Department Report --");
        System.out.println(service.generateDepartmentReport());
    }

    private static void printTableHeader() {
        System.out.printf("%-6s %-18s %-15s %-15s %-10s%n",
                "ID", "Name", "Department", "Designation", "Salary");
        System.out.println("---------------------------------------------------------------");
    }

    // ---------------- Input helpers ----------------

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
