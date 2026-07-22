/**
 * Student.java
 *
 * Simple model class that represents one student record.
 * This is basically just a data holder (POJO) - all the actual
 * logic for adding/updating/deleting students lives in StudentService.
 *
 * Author: (Auspify Software Development Internship - Task 1)
 */
public class Student {

    // Using a static counter so every new student automatically gets
    // a unique roll number instead of me having to track it manually.
    private static int idCounter = 1;

    private final int rollNumber;
    private String name;
    private int age;
    private String course;
    private double marks;

    public Student(String name, int age, String course, double marks) {
        this.rollNumber = idCounter++;
        this.name = name;
        this.age = age;
        this.course = course;
        this.marks = marks;
    }

    // ---------- Getters ----------
    public int getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public double getMarks() {
        return marks;
    }

    // ---------- Setters (needed for the "update" feature) ----------
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    /**
     * Nicely formats a student record so it lines up in a table
     * when we print the whole list out.
     */
    @Override
    public String toString() {
        return String.format("%-6d %-18s %-5d %-15s %-6.2f",
                rollNumber, name, age, course, marks);
    }
}
