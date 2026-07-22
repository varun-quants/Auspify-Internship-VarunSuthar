import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * TaskService.java
 *
 * All the logic for the task manager: adding tasks, updating their
 * status, deleting them, and sorting/filtering the list.
 *
 * Storage is (again) just an in-memory ArrayList - keeping it simple
 * since this is a console-based practice project.
 */
public class TaskService {

    private final List<Task> tasks = new ArrayList<>();

    public Task addTask(String title, String description, LocalDate deadline, Task.Priority priority) {
        Task task = new Task(title, description, deadline, priority);
        tasks.add(task);
        return task;
    }

    public Task findById(int taskId) {
        for (Task t : tasks) {
            if (t.getTaskId() == taskId) {
                return t;
            }
        }
        return null;
    }

    public boolean updateStatus(int taskId, Task.Status newStatus) {
        Task task = findById(taskId);
        if (task == null) {
            return false;
        }
        task.setStatus(newStatus);
        return true;
    }

    public boolean deleteTask(int taskId) {
        return tasks.removeIf(t -> t.getTaskId() == taskId);
    }

    public List<Task> getAllTasks() {
        return tasks;
    }

    public boolean isEmpty() {
        return tasks.isEmpty();
    }

    /**
     * Returns a NEW list sorted by deadline (earliest first) so the
     * original list order isn't disturbed. Using Comparator.comparing
     * because LocalDate already implements Comparable nicely.
     */
    public List<Task> getTasksSortedByDeadline() {
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort(Comparator.comparing(Task::getDeadline));
        return sorted;
    }

    /**
     * Sorted by priority, HIGH first. Priority enum order is
     * LOW, MEDIUM, HIGH so I reverse the natural ordinal order.
     */
    public List<Task> getTasksSortedByPriority() {
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort(Comparator.comparing(Task::getPriority).reversed());
        return sorted;
    }

    public List<Task> getOverdueTasks() {
        List<Task> results = new ArrayList<>();
        for (Task t : tasks) {
            if (t.isOverdue()) {
                results.add(t);
            }
        }
        return results;
    }

    public List<Task> filterByStatus(Task.Status status) {
        List<Task> results = new ArrayList<>();
        for (Task t : tasks) {
            if (t.getStatus() == status) {
                results.add(t);
            }
        }
        return results;
    }

    /**
     * Quick summary for the "dashboard" view - counts tasks in each
     * status bucket plus how many are overdue.
     */
    public String generateSummary() {
        if (tasks.isEmpty()) {
            return "No tasks added yet.";
        }
        int pending = filterByStatus(Task.Status.PENDING).size();
        int inProgress = filterByStatus(Task.Status.IN_PROGRESS).size();
        int completed = filterByStatus(Task.Status.COMPLETED).size();
        int overdue = getOverdueTasks().size();

        return "Total tasks: " + tasks.size() + "\n" +
                "Pending: " + pending + "\n" +
                "In Progress: " + inProgress + "\n" +
                "Completed: " + completed + "\n" +
                "Overdue: " + overdue;
    }
}
