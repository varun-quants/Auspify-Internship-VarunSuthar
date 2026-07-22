/**
 * Transaction.java
 *
 * Keeps a small record every time a book is issued or returned.
 * This is used later for the "Generate Reports" feature - basically
 * a simple log/history table.
 */
public class Transaction {

    public enum Type { ISSUE, RETURN }

    private final int bookId;
    private final String bookTitle;
    private final String memberName;
    private final Type type;

    public Transaction(int bookId, String bookTitle, String memberName, Type type) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.memberName = memberName;
        this.type = type;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getMemberName() {
        return memberName;
    }

    public Type getType() {
        return type;
    }

    @Override
    public String toString() {
        // e.g. "[ISSUE ] Book #1001 'Clean Code' -> Alice"
        String arrow = (type == Type.ISSUE) ? "->" : "<-";
        return String.format("[%-6s] Book #%d '%s' %s %s",
                type, bookId, bookTitle, arrow, memberName);
    }
}
