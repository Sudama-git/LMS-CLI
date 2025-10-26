
import java.util.*;

public class DataStore {
    public static final Map<String, Student> students = new HashMap<>();
    public static final Map<String, Instructor> instructors = new HashMap<>();
    public static final Map<Integer, Course> courses = new HashMap<>();

    private static int courseIdSeq = 1;
    private static int assignmentIdSeq = 1;

    public static synchronized int nextCourseId() {
        return courseIdSeq++;
    }

    public static synchronized int nextAssignmentId() {
        return assignmentIdSeq++;
    }

    public static boolean usernameExists(String username) {
        return students.containsKey(username) || instructors.containsKey(username);
    }

    public static boolean courseTitleExistsForInstructor(String title, String instructorUsername) {
        for (Course c : courses.values()) {
            if (c.getInstructorUsername().equals(instructorUsername) && c.getTitle().equalsIgnoreCase(title)) {
                return true;
            }
        }
        return false;
    }
}
