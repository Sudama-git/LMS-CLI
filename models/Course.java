
import java.util.*;

public class Course {
    private final int id;
    private final String title;
    private final String instructorUsername;
    private final Set<String> studentUsernames = new HashSet<>();
    private final List<Assignment> assignments = new ArrayList<>();

    public Course(int id, String title, String instructorUsername) {
        this.id = id;
        this.title = title;
        this.instructorUsername = instructorUsername;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getInstructorUsername() { return instructorUsername; }
    public Set<String> getStudentUsernames() { return studentUsernames; }
    public List<Assignment> getAssignments() { return assignments; }
}
