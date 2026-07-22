/**
 * Employee.java
 *
 * Model class representing one employee record.
 * Task 4 - Employee Management System (Auspify Internship)
 */
public class Employee {

    private static int idCounter = 5001; // starting from a "realistic" ID range

    private final int employeeId;
    private String name;
    private String department;
    private String designation;
    private double salary;

    public Employee(String name, String department, String designation, double salary) {
        this.employeeId = idCounter++;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
    }

    // ---------- Getters ----------
    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public double getSalary() {
        return salary;
    }

    // ---------- Setters ----------
    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return String.format("%-6d %-18s %-15s %-15s %-10.2f",
                employeeId, name, department, designation, salary);
    }
}
