import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * EmployeeService.java
 *
 * Handles all the logic for managing employee records: CRUD operations,
 * searching by department/name, and building simple reports
 * (headcount + average salary per department).
 *
 * I used a HashMap in generateDepartmentReport() to group employees -
 * this was the cleanest way I found instead of looping through the
 * list once per department.
 */
public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();

    public Employee addEmployee(String name, String department, String designation, double salary) {
        Employee emp = new Employee(name, department, designation, salary);
        employees.add(emp);
        return emp;
    }

    public Employee findById(int employeeId) {
        for (Employee e : employees) {
            if (e.getEmployeeId() == employeeId) {
                return e;
            }
        }
        return null;
    }

    public boolean updateEmployee(int employeeId, String name, String department, String designation, double salary) {
        Employee emp = findById(employeeId);
        if (emp == null) {
            return false;
        }
        emp.setName(name);
        emp.setDepartment(department);
        emp.setDesignation(designation);
        emp.setSalary(salary);
        return true;
    }

    public boolean deleteEmployee(int employeeId) {
        return employees.removeIf(e -> e.getEmployeeId() == employeeId);
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public boolean isEmpty() {
        return employees.isEmpty();
    }

    // -------- Search --------

    public List<Employee> searchByName(String keyword) {
        List<Employee> results = new ArrayList<>();
        String lower = keyword.toLowerCase();
        for (Employee e : employees) {
            if (e.getName().toLowerCase().contains(lower)) {
                results.add(e);
            }
        }
        return results;
    }

    public List<Employee> searchByDepartment(String department) {
        List<Employee> results = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getDepartment().equalsIgnoreCase(department)) {
                results.add(e);
            }
        }
        return results;
    }

    // -------- Reports --------

    /**
     * Groups employees by department and works out headcount + average
     * salary for each one. Returns the finished text ready to print.
     */
    public String generateDepartmentReport() {
        if (employees.isEmpty()) {
            return "No employee records yet.";
        }

        // department name -> running total salary
        Map<String, Double> salaryTotals = new HashMap<>();
        // department name -> headcount
        Map<String, Integer> headCounts = new HashMap<>();

        for (Employee e : employees) {
            String dept = e.getDepartment();
            salaryTotals.merge(dept, e.getSalary(), Double::sum);
            headCounts.merge(dept, 1, Integer::sum);
        }

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-20s %-10s %-12s%n", "Department", "Count", "Avg Salary"));
        sb.append("--------------------------------------------\n");
        for (String dept : headCounts.keySet()) {
            int count = headCounts.get(dept);
            double avg = salaryTotals.get(dept) / count;
            sb.append(String.format("%-20s %-10d %-12.2f%n", dept, count, avg));
        }
        return sb.toString();
    }
}
