
import java.util.*;

public class CourseService {

    public List<Course> listAllCourses() {
        List<Course> list = new ArrayList<>(DataStore.courses.values());
        list.sort(Comparator.comparingInt(Course::getId));
        return list;
    }

    public Course getCourseById(int id) {
        return DataStore.courses.get(id);
    }
}
