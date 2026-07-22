import java.util.ArrayList;
import java.util.List;

/**
 * LibraryService.java
 *
 * All the logic for managing books and transactions lives here, kept
 * separate from Main so the menu code stays readable.
 *
 * Storage: two ArrayLists in memory (books + transaction history).
 * Nothing is saved to a real database yet - would be a good next step
 * if I extend this project later with JDBC.
 */
public class LibraryService {

    private final List<Book> books = new ArrayList<>();
    private final List<Transaction> transactions = new ArrayList<>();

    // -------- Book management --------

    public Book addBook(String title, String author, int copies) {
        Book book = new Book(title, author, copies);
        books.add(book);
        return book;
    }

    public Book findBookById(int bookId) {
        for (Book b : books) {
            if (b.getBookId() == bookId) {
                return b;
            }
        }
        return null;
    }

    public List<Book> searchByTitle(String keyword) {
        List<Book> results = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        for (Book b : books) {
            // "contains" search so partial titles work too
            if (b.getTitle().toLowerCase().contains(lowerKeyword)) {
                results.add(b);
            }
        }
        return results;
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public boolean isEmpty() {
        return books.isEmpty();
    }

    // -------- Issue / Return --------

    /**
     * Tries to issue a book to a member.
     * Returns a status message explaining what happened - easier for
     * Main to just print the result than to return booleans + reasons.
     */
    public String issueBook(int bookId, String memberName) {
        Book book = findBookById(bookId);
        if (book == null) {
            return "No book found with ID " + bookId;
        }
        if (!book.issueCopy()) {
            return "Sorry, all copies of \"" + book.getTitle() + "\" are currently issued.";
        }
        transactions.add(new Transaction(bookId, book.getTitle(), memberName, Transaction.Type.ISSUE));
        return "Book \"" + book.getTitle() + "\" issued to " + memberName + ".";
    }

    public String returnBook(int bookId, String memberName) {
        Book book = findBookById(bookId);
        if (book == null) {
            return "No book found with ID " + bookId;
        }
        book.returnCopy();
        transactions.add(new Transaction(bookId, book.getTitle(), memberName, Transaction.Type.RETURN));
        return "Book \"" + book.getTitle() + "\" returned by " + memberName + ". Thanks!";
    }

    // -------- Reports --------

    public List<Transaction> getTransactionHistory() {
        return transactions;
    }

    /**
     * Simple report: how many copies of each book are currently out
     * (issued) vs on the shelf. Useful for the librarian at a glance.
     */
    public String generateAvailabilityReport() {
        if (books.isEmpty()) {
            return "No books in the system yet.";
        }
        StringBuilder sb = new StringBuilder();
        int totalBooks = 0;
        int totalAvailable = 0;
        for (Book b : books) {
            totalBooks += b.getTotalCopies();
            totalAvailable += b.getAvailableCopies();
        }
        sb.append("Total titles: ").append(books.size()).append("\n");
        sb.append("Total copies (all titles): ").append(totalBooks).append("\n");
        sb.append("Currently available: ").append(totalAvailable).append("\n");
        sb.append("Currently issued out: ").append(totalBooks - totalAvailable);
        return sb.toString();
    }
}
