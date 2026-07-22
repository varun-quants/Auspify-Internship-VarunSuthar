import java.util.List;
import java.util.Scanner;

/**
 * Main.java
 *
 * Task 1 - Student Management System
 * Auspify Software Development Internship
 *
 * A simple console-based app to manage student records:
 * add, update, delete and view students, plus a small search feature.
 *
 * I kept the design in 3 layers like we learned:
 *   Student        -> model (the data)
 *   StudentService  -> service (the logic / "database")
 *   Main            -> UI (menu + Scanner input)
 *
 * This makes it a lot easier to test and change things later without
 * breaking the menu code.
 */
public class Main {

    // One Scanner for the whole program - reusing it everywhere so we
    // don't accidentally close System.in halfway through.
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService service = new StudentService();

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("====================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> updateStudent();
                case 3 -> deleteStudent();
                case 4 -> viewAllStudents();
                case 5 -> searchByCourse();
                case 6 -> {
                    System.out.println("Exiting... Thank you!");
                    running = false;
                }
                default -> System.out.println("Invalid choice, please try again.\n");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Add Student");
        System.out.println("2. Update Student");
        System.out.println("3. Delete Student");
        System.out.println("4. View All Students");
        System.out.println("5. Search Student by Course");
        System.out.println("6. Exit");
    }

    // ---------------- Menu actions ----------------

    private static void addStudent() {
        System.out.println("\n-- Add New Student --");
        String name = readLine("Name: ");
        int age = readInt("Age: ");
        String course = readLine("Course: ");
        double marks = readDouble("Marks (out of 100): ");

        Student created = service.addStudent(name, age, course, marks);
        System.out.println("Student added successfully! Assigned Roll No: " + created.getRollNumber());
    }

    private static void updateStudent() {
        System.out.println("\n-- Update Student --");
        int roll = readInt("Enter Roll Number to update: ");

        // Check first so we don't waste the user's time typing new
        // details for a student that doesn't exist.
        if (service.findByRollNumber(roll) == null) {
            System.out.println("No student found with roll number " + roll);
            return;
        }

        String name = readLine("New Name: ");
        int age = readInt("New Age: ");
        String course = readLine("New Course: ");
        double marks = readDouble("New Marks: ");

        boolean success = service.updateStudent(roll, name, age, course, marks);
        System.out.println(success ? "Student updated successfully!" : "Update failed.");
    }

    private static void deleteStudent() {
        System.out.println("\n-- Delete Student --");
        int roll = readInt("Enter Roll Number to delete: ");
        boolean removed = service.deleteStudent(roll);
        System.out.println(removed ? "Student deleted." : "No student found with that roll number.");
    }

    private static void viewAllStudents() {
        System.out.println("\n-- All Students --");
        if (service.isEmpty()) {
            System.out.println("No records to display.");
            return;
        }
        printTableHeader();
        for (Student s : service.getAllStudents()) {
            System.out.println(s);
        }
    }

    private static void searchByCourse() {
        System.out.println("\n-- Search by Course --");
        String course = readLine("Enter course name: ");
        List<Student> results = service.searchByCourse(course);

        if (results.isEmpty()) {
            System.out.println("No students found for course: " + course);
            return;
        }
        printTableHeader();
        for (Student s : results) {
            System.out.println(s);
        }
    }

    private static void printTableHeader() {
        System.out.printf("%-6s %-18s %-5s %-15s %-6s%n",
                "Roll", "Name", "Age", "Course", "Marks");
        System.out.println("---------------------------------------------------");
    }

    // ---------------- Input helpers ----------------
    // Wrapping Scanner calls in try/catch so the program doesn't crash
    // if the user types letters where a number is expected.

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
