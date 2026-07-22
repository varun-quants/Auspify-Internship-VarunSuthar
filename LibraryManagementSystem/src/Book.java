/**
 * Book.java
 *
 * Model class for a single book record in the library.
 * Task 2 - Library Management System (Auspify Internship)
 */
public class Book {

    // Auto-generated book ID so I don't have to ask the librarian
    // (i.e. the user) to make one up every time.
    private static int idCounter = 1001;

    private final int bookId;
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies; // copies that are NOT currently issued

    public Book(String title, String author, int totalCopies) {
        this.bookId = idCounter++;
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies; // all copies start on the shelf
    }

    // ---------- Getters ----------
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    // ---------- Setters ----------
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Adds more physical copies of the book to the library
     * (also increases how many are available right now).
     */
    public void addCopies(int amount) {
        totalCopies += amount;
        availableCopies += amount;
    }

    /**
     * Called when a copy is issued to someone.
     * Returns false if there isn't a copy free to give out.
     */
    public boolean issueCopy() {
        if (availableCopies <= 0) {
            return false;
        }
        availableCopies--;
        return true;
    }

    /**
     * Called when a copy is returned.
     * Capped at totalCopies just in case something weird happens
     * (like returning a book twice by mistake).
     */
    public void returnCopy() {
        if (availableCopies < totalCopies) {
            availableCopies++;
        }
    }

    public boolean isAvailable() {
        return availableCopies > 0;
    }

    @Override
    public String toString() {
        return String.format("%-6d %-25s %-18s %-8d %-10d",
                bookId, title, author, totalCopies, availableCopies);
    }
}
