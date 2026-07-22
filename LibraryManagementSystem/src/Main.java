import java.util.List;
import java.util.Scanner;

/**
 * Main.java
 *
 * Task 2 - Library Management System
 * Auspify Software Development Internship
 *
 * Console app for managing a small library: add books, issue/return
 * copies, search by title, and view a basic report.
 *
 * Same layered style as my other project:
 *   Book / Transaction  -> model classes
 *   LibraryService      -> all the logic
 *   Main                -> menu + input handling only
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final LibraryService service = new LibraryService();

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("     LIBRARY MANAGEMENT SYSTEM");
        System.out.println("====================================");

        // seed a couple of books so the menu isn't empty on first run
        // (makes it easier to demo without typing everything from scratch)
        service.addBook("Clean Code", "Robert C. Martin", 3);
        service.addBook("Introduction to Algorithms", "Cormen et al.", 2);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addBook();
                case 2 -> issueBook();
                case 3 -> returnBook();
                case 4 -> viewAllBooks();
                case 5 -> searchBook();
                case 6 -> viewReport();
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
        System.out.println("1. Add Book");
        System.out.println("2. Issue Book");
        System.out.println("3. Return Book");
        System.out.println("4. View All Books");
        System.out.println("5. Search Book by Title");
        System.out.println("6. Generate Report");
        System.out.println("7. Exit");
    }

    private static void addBook() {
        System.out.println("\n-- Add New Book --");
        String title = readLine("Title: ");
        String author = readLine("Author: ");
        int copies = readInt("Number of copies: ");

        Book book = service.addBook(title, author, copies);
        System.out.println("Book added! ID: " + book.getBookId());
    }

    private static void issueBook() {
        System.out.println("\n-- Issue Book --");
        int id = readInt("Book ID: ");
        String member = readLine("Member Name: ");
        System.out.println(service.issueBook(id, member));
    }

    private static void returnBook() {
        System.out.println("\n-- Return Book --");
        int id = readInt("Book ID: ");
        String member = readLine("Member Name: ");
        System.out.println(service.returnBook(id, member));
    }

    private static void viewAllBooks() {
        System.out.println("\n-- All Books --");
        if (service.isEmpty()) {
            System.out.println("No books in the library yet.");
            return;
        }
        printTableHeader();
        for (Book b : service.getAllBooks()) {
            System.out.println(b);
        }
    }

    private static void searchBook() {
        System.out.println("\n-- Search Book --");
        String keyword = readLine("Enter title (or part of it): ");
        List<Book> results = service.searchByTitle(keyword);

        if (results.isEmpty()) {
            System.out.println("No matching books found.");
            return;
        }
        printTableHeader();
        for (Book b : results) {
            System.out.println(b);
        }
    }

    private static void viewReport() {
        System.out.println("\n-- Library Report --");
        System.out.println(service.generateAvailabilityReport());

        System.out.println("\n-- Recent Transactions --");
        List<Transaction> history = service.getTransactionHistory();
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction t : history) {
                System.out.println(t);
            }
        }
    }

    private static void printTableHeader() {
        System.out.printf("%-6s %-25s %-18s %-8s %-10s%n",
                "ID", "Title", "Author", "Total", "Available");
        System.out.println("--------------------------------------------------------------");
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
}
