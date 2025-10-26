
import java.util.*;

public class InstructorService {

    public Course createCourse(Instructor instructor, String title) {
        InputValidator.requireNonEmpty(title, "course title");
        if (DataStore.courseTitleExistsForInstructor(title, instructor.getUsername())) {
            throw new IllegalArgumentException("You already have a course with this title.");
        }
        int id = DataStore.nextCourseId();
        Course c = new Course(id, title, instructor.getUsername());
        DataStore.courses.put(id, c);
        return c;
    }

    public Assignment addAssignment(Course course, String title, String description, String dueDate) {
        InputValidator.requireNonEmpty(title, "assignment title");
        InputValidator.requireNonEmpty(description, "assignment description");
        InputValidator.requireNonEmpty(dueDate, "due date");
        int id = DataStore.nextAssignmentId();
        Assignment a = new Assignment(id, title, description, dueDate);
        course.getAssignments().add(a);
        return a;
    }

    public List<Course> getCoursesByInstructor(String instructorUsername) {
        List<Course> list = new ArrayList<>();
        for (Course c : DataStore.courses.values()) {
            if (c.getInstructorUsername().equals(instructorUsername)) {
                list.add(c);
            }
        }
        return list;
    }
}
