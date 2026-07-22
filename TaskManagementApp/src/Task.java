import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Task.java
 *
 * Model class for one task/to-do item.
 * Task 6 - Task Management App (Auspify Internship)
 *
 * Using java.time.LocalDate for the deadline instead of just a String -
 * this lets me actually sort tasks by date properly and check if
 * something is overdue, rather than comparing text.
 */
public class Task {

    public enum Priority { LOW, MEDIUM, HIGH }
    public enum Status { PENDING, IN_PROGRESS, COMPLETED }

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static int idCounter = 1;

    private final int taskId;
    private String title;
    private String description;
    private LocalDate deadline;
    private Priority priority;
    private Status status;

    public Task(String title, String description, LocalDate deadline, Priority priority) {
        this.taskId = idCounter++;
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.priority = priority;
        this.status = Status.PENDING; // every task starts as pending
    }

    // ---------- Getters ----------
    public int getTaskId() {
        return taskId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public Priority getPriority() {
        return priority;
    }

    public Status getStatus() {
        return status;
    }

    // ---------- Setters ----------
    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    /**
     * A task is "overdue" if its deadline has passed and it's still
     * not marked completed.
     */
    public boolean isOverdue() {
        return status != Status.COMPLETED && deadline.isBefore(LocalDate.now());
    }

    @Override
    public String toString() {
        String overdueFlag = isOverdue() ? " [OVERDUE]" : "";
        return String.format("%-4d %-25s %-12s %-8s %-12s%s",
                taskId, title, deadline.format(DATE_FORMAT), priority, status, overdueFlag);
    }
}
