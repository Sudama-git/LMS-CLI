
public class AuthService {

    public void registerStudent(String username, String password, String fullName) {
        InputValidator.requireNonEmpty(username, "username");
        InputValidator.requireNonEmpty(password, "password");
        InputValidator.requireNonEmpty(fullName, "full name");

        if (DataStore.usernameExists(username)) {
            throw new IllegalArgumentException("Username already taken.");
        }
        DataStore.students.put(username, new Student(username, password, fullName));
    }

    public void registerInstructor(String username, String password, String fullName) {
        InputValidator.requireNonEmpty(username, "username");
        InputValidator.requireNonEmpty(password, "password");
        InputValidator.requireNonEmpty(fullName, "full name");

        if (DataStore.usernameExists(username)) {
            throw new IllegalArgumentException("Username already taken.");
        }
        DataStore.instructors.put(username, new Instructor(username, password, fullName));
    }

    public Student loginStudent(String username, String password) {
        Student s = DataStore.students.get(username);
        if (s != null && s.getPassword().equals(password)) {
            return s;
        }
        return null;
    }

    public Instructor loginInstructor(String username, String password) {
        Instructor i = DataStore.instructors.get(username);
        if (i != null && i.getPassword().equals(password)) {
            return i;
        }
        return null;
    }
}
