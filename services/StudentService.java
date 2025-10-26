
import java.util.*;

public class StudentService {

    public void enrollInCourse(Student student, int courseId) {
        Course c = DataStore.courses.get(courseId);
        if (c == null) {
            throw new IllegalArgumentException("Course not found.");
        }
        if (student.getEnrolledCourseIds().contains(courseId)) {
            throw new IllegalArgumentException("Already enrolled in this course.");
        }
        student.getEnrolledCourseIds().add(courseId);
        c.getStudentUsernames().add(student.getUsername());
    }

    public List<Course> getEnrolledCourses(Student student) {
        List<Course> list = new ArrayList<>();
        for (Integer id : student.getEnrolledCourseIds()) {
            Course c = DataStore.courses.get(id);
            if (c != null) list.add(c);
        }
        return list;
    }
}
