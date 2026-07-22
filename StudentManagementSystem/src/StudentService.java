import java.util.ArrayList;
import java.util.List;

/**
 * StudentService.java
 *
 * This class holds all the "business logic" for the app - basically
 * everything that isn't UI and isn't just plain data. I split it out
 * from Main so the menu code doesn't get cluttered with logic.
 *
 * Storage is just an ArrayList in memory for now (task didn't ask for
 * a real database, so keeping it simple - everything resets when the
 * program closes).
 */
public class StudentService {

    // This is our "database" for the session.
    private final List<Student> studentList = new ArrayList<>();

    /**
     * Adds a new student to the list.
     * Returns the student that was created so Main can show its roll number.
     */
    public Student addStudent(String name, int age, String course, double marks) {
        Student newStudent = new Student(name, age, course, marks);
        studentList.add(newStudent);
        return newStudent;
    }

    /**
     * Looks for a student by roll number.
     * Returns null if nothing is found - Main checks for that before using it.
     */
    public Student findByRollNumber(int rollNumber) {
        for (Student s : studentList) {
            if (s.getRollNumber() == rollNumber) {
                return s;
            }
        }
        return null; // not found
    }

    /**
     * Updates an existing student's details.
     * Returns true if it worked, false if the roll number didn't exist.
     */
    public boolean updateStudent(int rollNumber, String name, int age, String course, double marks) {
        Student student = findByRollNumber(rollNumber);
        if (student == null) {
            return false;
        }
        student.setName(name);
        student.setAge(age);
        student.setCourse(course);
        student.setMarks(marks);
        return true;
    }

    /**
     * Deletes a student by roll number.
     * Uses removeIf so I don't have to loop and remove manually (avoids
     * ConcurrentModificationException too).
     */
    public boolean deleteStudent(int rollNumber) {
        return studentList.removeIf(s -> s.getRollNumber() == rollNumber);
    }

    /**
     * Returns all students currently stored. Main just prints these.
     */
    public List<Student> getAllStudents() {
        return studentList;
    }

    /**
     * Extra feature - basic search by course name (case-insensitive).
     * Not required by the task sheet but useful and easy to add.
     */
    public List<Student> searchByCourse(String course) {
        List<Student> result = new ArrayList<>();
        for (Student s : studentList) {
            if (s.getCourse().equalsIgnoreCase(course)) {
                result.add(s);
            }
        }
        return result;
    }

    public boolean isEmpty() {
        return studentList.isEmpty();
    }
}
