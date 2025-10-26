
import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final AuthService authService = new AuthService();
    private static final StudentService studentService = new StudentService();
    private static final InstructorService instructorService = new InstructorService();
    private static final CourseService courseService = new CourseService();

    public static void main(String[] args) {
        seedDemoData();
        while (true) {
            ConsoleHelper.clear();
            System.out.println("=== LMS-CLI ===");
            System.out.println("1) Student Login");
            System.out.println("2) Student Register");
            System.out.println("3) Instructor Login");
            System.out.println("4) Instructor Register");
            System.out.println("5) List All Courses");
            System.out.println("0) Exit");
            int choice = ConsoleHelper.readInt("Choose option: ", 0, 5);
            switch (choice) {
                case 1:
                    handleStudentLogin();
                    break;
                case 2:
                    handleStudentRegister();
                    break;
                case 3:
                    handleInstructorLogin();
                    break;
                case 4:
                    handleInstructorRegister();
                    break;
                case 5:
                    ConsoleHelper.clear();
                    listAllCourses();
                    ConsoleHelper.pause();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    return;
            }
        }
    }

    private static void handleStudentRegister() {
        ConsoleHelper.clear();
        System.out.println("=== Student Registration ===");
        String username = ConsoleHelper.readNonEmpty("Username: ");
        String password = ConsoleHelper.readNonEmpty("Password: ");
        String fullName = ConsoleHelper.readNonEmpty("Full Name: ");
        try {
            authService.registerStudent(username, password, fullName);
            System.out.println("Student registered successfully!");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        ConsoleHelper.pause();
    }

    private static void handleInstructorRegister() {
        ConsoleHelper.clear();
        System.out.println("=== Instructor Registration ===");
        String username = ConsoleHelper.readNonEmpty("Username: ");
        String password = ConsoleHelper.readNonEmpty("Password: ");
        String fullName = ConsoleHelper.readNonEmpty("Full Name: ");
        try {
            authService.registerInstructor(username, password, fullName);
            System.out.println("Instructor registered successfully!");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        ConsoleHelper.pause();
    }

    private static void handleStudentLogin() {
        ConsoleHelper.clear();
        System.out.println("=== Student Login ===");
        String username = ConsoleHelper.readNonEmpty("Username: ");
        String password = ConsoleHelper.readNonEmpty("Password: ");
        Student student = authService.loginStudent(username, password);
        if (student == null) {
            System.out.println("Invalid credentials.");
            ConsoleHelper.pause();
            return;
        }
        studentMenu(student);
    }

    private static void handleInstructorLogin() {
        ConsoleHelper.clear();
        System.out.println("=== Instructor Login ===");
        String username = ConsoleHelper.readNonEmpty("Username: ");
        String password = ConsoleHelper.readNonEmpty("Password: ");
        Instructor instructor = authService.loginInstructor(username, password);
        if (instructor == null) {
            System.out.println("Invalid credentials.");
            ConsoleHelper.pause();
            return;
        }
        instructorMenu(instructor);
    }

    private static void studentMenu(Student student) {
        while (true) {
            ConsoleHelper.clear();
            System.out.println("=== Student Menu (" + student.getFullName() + ") ===");
            System.out.println("1) List All Courses");
            System.out.println("2) Enroll in Course");
            System.out.println("3) View My Courses");
            System.out.println("4) View Assignments in a Course");
            System.out.println("0) Logout");
            int choice = ConsoleHelper.readInt("Choose option: ", 0, 4);
            switch (choice) {
                case 1:
                    listAllCourses();
                    ConsoleHelper.pause();
                    break;
                case 2:
                    enrollFlow(student);
                    break;
                case 3:
                    listStudentCourses(student);
                    ConsoleHelper.pause();
                    break;
                case 4:
                    viewAssignmentsFlow(student);
                    break;
                case 0:
                    return;
            }
        }
    }

    private static void instructorMenu(Instructor instructor) {
        while (true) {
            ConsoleHelper.clear();
            System.out.println("=== Instructor Menu (" + instructor.getFullName() + ") ===");
            System.out.println("1) Create Course");
            System.out.println("2) List My Courses");
            System.out.println("3) Add Assignment to a Course");
            System.out.println("4) View Students in My Course");
            System.out.println("0) Logout");
            int choice = ConsoleHelper.readInt("Choose option: ", 0, 4);
            switch (choice) {
                case 1:
                    createCourseFlow(instructor);
                    break;
                case 2:
                    listInstructorCourses(instructor);
                    ConsoleHelper.pause();
                    break;
                case 3:
                    addAssignmentFlow(instructor);
                    break;
                case 4:
                    viewStudentsInCourseFlow(instructor);
                    break;
                case 0:
                    return;
            }
        }
    }

    private static void listAllCourses() {
        List<Course> courses = courseService.listAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        System.out.println("ID | Title | Instructor");
        for (Course c : courses) {
            System.out.println(c.getId() + " | " + c.getTitle() + " | " + c.getInstructorUsername());
        }
    }

    private static void listStudentCourses(Student s) {
        List<Course> enrolled = studentService.getEnrolledCourses(s);
        if (enrolled.isEmpty()) {
            System.out.println("You are not enrolled in any courses.");
            return;
        }
        System.out.println("My Courses:");
        for (Course c : enrolled) {
            System.out.println("- [" + c.getId() + "] " + c.getTitle());
        }
    }

    private static void enrollFlow(Student s) {
        listAllCourses();
        int id = ConsoleHelper.readInt("Enter Course ID to enroll: ", 1, Integer.MAX_VALUE);
        try {
            studentService.enrollInCourse(s, id);
            System.out.println("Enrolled successfully!");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        ConsoleHelper.pause();
    }

    private static void viewAssignmentsFlow(Student s) {
        listStudentCourses(s);
        int id = ConsoleHelper.readInt("Enter Course ID to view assignments: ", 1, Integer.MAX_VALUE);
        Course c = courseService.getCourseById(id);
        if (c == null || !s.getEnrolledCourseIds().contains(c.getId())) {
            System.out.println("You are not enrolled in this course or invalid course.");
            ConsoleHelper.pause();
            return;
        }
        List<Assignment> asgs = c.getAssignments();
        if (asgs.isEmpty()) {
            System.out.println("No assignments yet.");
        } else {
            System.out.println("Assignments for " + c.getTitle() + ":");
            for (Assignment a : asgs) {
                System.out.println("- [" + a.getId() + "] " + a.getTitle() + " (Due: " + a.getDueDate() + ")");
                System.out.println("  " + a.getDescription());
            }
        }
        ConsoleHelper.pause();
    }

    private static void createCourseFlow(Instructor i) {
        String title = ConsoleHelper.readNonEmpty("Course Title: ");
        try {
            Course course = instructorService.createCourse(i, title);
            System.out.println("Course created with ID: " + course.getId());
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        ConsoleHelper.pause();
    }

    private static void addAssignmentFlow(Instructor i) {
        listInstructorCourses(i);
        int id = ConsoleHelper.readInt("Enter Course ID: ", 1, Integer.MAX_VALUE);
        Course c = courseService.getCourseById(id);
        if (c == null || !i.getUsername().equals(c.getInstructorUsername())) {
            System.out.println("Invalid course or not the instructor of this course.");
            ConsoleHelper.pause();
            return;
        }
        String title = ConsoleHelper.readNonEmpty("Assignment Title: ");
        String desc = ConsoleHelper.readNonEmpty("Description: ");
        String due = ConsoleHelper.readNonEmpty("Due Date (e.g., 2025-10-31): ");
        Assignment a = instructorService.addAssignment(c, title, desc, due);
        System.out.println("Assignment added with ID: " + a.getId());
        ConsoleHelper.pause();
    }

    private static void viewStudentsInCourseFlow(Instructor i) {
        listInstructorCourses(i);
        int id = ConsoleHelper.readInt("Enter Course ID: ", 1, Integer.MAX_VALUE);
        Course c = courseService.getCourseById(id);
        if (c == null || !i.getUsername().equals(c.getInstructorUsername())) {
            System.out.println("Invalid course or not the instructor of this course.");
            ConsoleHelper.pause();
            return;
        }
        Set<String> students = c.getStudentUsernames();
        if (students.isEmpty()) {
            System.out.println("No students enrolled yet.");
        } else {
            System.out.println("Students enrolled in " + c.getTitle() + ":");
            for (String u : students) {
                Student s = DataStore.students.get(u);
                System.out.println("- " + s.getFullName() + " (" + s.getUsername() + ")");
            }
        }
        ConsoleHelper.pause();
    }

    private static void listInstructorCourses(Instructor i) {
        List<Course> courses = instructorService.getCoursesByInstructor(i.getUsername());
        if (courses.isEmpty()) {
            System.out.println("You have no courses.");
            return;
        }
        System.out.println("ID | Title");
        for (Course c : courses) {
            System.out.println(c.getId() + " | " + c.getTitle());
        }
    }

    private static void seedDemoData() {
        // Create a demo instructor and two courses for quick testing
        try {
            authService.registerInstructor("inst1", "pass", "Demo Instructor");
            Instructor inst = authService.loginInstructor("inst1", "pass");
            instructorService.createCourse(inst, "Java Basics");
            instructorService.createCourse(inst, "Data Structures");

            authService.registerStudent("stud1", "pass", "Demo Student");
        } catch (Exception ignored) {}
    }
}
