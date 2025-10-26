
import java.util.*;

public class Student {
    private final String username;
    private String password;
    private String fullName;
    private final Set<Integer> enrolledCourseIds = new HashSet<>();

    public Student(String username, String password, String fullName) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public void setPassword(String password) { this.password = password; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public Set<Integer> getEnrolledCourseIds() {
        return enrolledCourseIds;
    }
}
