import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Main.java
 *
 * Task 6 - Task Management App
 * Auspify Software Development Internship
 *
 * A productivity console app to add tasks with deadlines/priorities,
 * mark them in-progress or completed, and view them sorted or filtered.
 *
 * Layers:
 *   Task        -> model
 *   TaskService -> logic
 *   Main        -> menu / input handling
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final TaskService service = new TaskService();
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("        TASK MANAGEMENT APP");
        System.out.println("====================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addTask();
                case 2 -> updateTaskStatus();
                case 3 -> deleteTask();
                case 4 -> viewAllTasks();
                case 5 -> viewSortedTasks();
                case 6 -> viewOverdueTasks();
                case 7 -> viewSummary();
                case 8 -> {
                    System.out.println("Exiting... Stay productive!");
                    running = false;
                }
                default -> System.out.println("Invalid choice, try again.\n");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Add Task");
        System.out.println("2. Update Task Status");
        System.out.println("3. Delete Task");
        System.out.println("4. View All Tasks");
        System.out.println("5. View Tasks Sorted (by deadline / priority)");
        System.out.println("6. View Overdue Tasks");
        System.out.println("7. Dashboard Summary");
        System.out.println("8. Exit");
    }

    private static void addTask() {
        System.out.println("\n-- Add New Task --");
        String title = readLine("Title: ");
        String description = readLine("Description: ");
        LocalDate deadline = readDate("Deadline (yyyy-MM-dd): ");
        Task.Priority priority = readPriority();

        Task task = service.addTask(title, description, deadline, priority);
        System.out.println("Task added! ID: " + task.getTaskId());
    }

    private static void updateTaskStatus() {
        System.out.println("\n-- Update Task Status --");
        int id = readInt("Task ID: ");
        if (service.findById(id) == null) {
            System.out.println("No task found with ID " + id);
            return;
        }

        System.out.println("1. PENDING  2. IN_PROGRESS  3. COMPLETED");
        int option = readInt("Select new status: ");
        Task.Status status = switch (option) {
            case 1 -> Task.Status.PENDING;
            case 2 -> Task.Status.IN_PROGRESS;
            case 3 -> Task.Status.COMPLETED;
            default -> null;
        };

        if (status == null) {
            System.out.println("Invalid option.");
            return;
        }
        service.updateStatus(id, status);
        System.out.println("Task status updated to " + status + ".");
    }

    private static void deleteTask() {
        System.out.println("\n-- Delete Task --");
        int id = readInt("Task ID: ");
        boolean removed = service.deleteTask(id);
        System.out.println(removed ? "Task deleted." : "No task found with that ID.");
    }

    private static void viewAllTasks() {
        System.out.println("\n-- All Tasks --");
        if (service.isEmpty()) {
            System.out.println("No tasks yet - add one from the menu!");
            return;
        }
        printTableHeader();
        for (Task t : service.getAllTasks()) {
            System.out.println(t);
        }
    }

    private static void viewSortedTasks() {
        System.out.println("\n-- Sort Tasks --");
        System.out.println("1. By Deadline (earliest first)");
        System.out.println("2. By Priority (high first)");
        int option = readInt("Choose an option: ");

        List<Task> sorted;
        if (option == 1) {
            sorted = service.getTasksSortedByDeadline();
        } else if (option == 2) {
            sorted = service.getTasksSortedByPriority();
        } else {
            System.out.println("Invalid option.");
            return;
        }

        if (sorted.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }
        printTableHeader();
        for (Task t : sorted) {
            System.out.println(t);
        }
    }

    private static void viewOverdueTasks() {
        System.out.println("\n-- Overdue Tasks --");
        List<Task> overdue = service.getOverdueTasks();
        if (overdue.isEmpty()) {
            System.out.println("Nothing overdue - nice work!");
            return;
        }
        printTableHeader();
        for (Task t : overdue) {
            System.out.println(t);
        }
    }

    private static void viewSummary() {
        System.out.println("\n-- Dashboard Summary --");
        System.out.println(service.generateSummary());
    }

    private static void printTableHeader() {
        System.out.printf("%-4s %-25s %-12s %-8s %-12s%n",
                "ID", "Title", "Deadline", "Priority", "Status");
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

    private static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input, DATE_FORMAT);
            } catch (DateTimeParseException e) {
                System.out.println("Please use the format yyyy-MM-dd, e.g. 2026-08-15");
            }
        }
    }

    private static Task.Priority readPriority() {
        System.out.println("Priority: 1. LOW  2. MEDIUM  3. HIGH");
        while (true) {
            int option = readInt("Choose priority: ");
            switch (option) {
                case 1: return Task.Priority.LOW;
                case 2: return Task.Priority.MEDIUM;
                case 3: return Task.Priority.HIGH;
                default: System.out.println("Please choose 1, 2 or 3.");
            }
        }
    }
}
