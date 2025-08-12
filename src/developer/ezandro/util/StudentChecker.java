package developer.ezandro.util;

import developer.ezandro.model.Student;
import java.util.List;

public class StudentChecker {
    public static boolean hasNoStudentsRegistered(List<Student> students) {
        if (students.isEmpty()) {
            System.out.printf("No students registered yet. Please register a student first (option [1]).%n");
            return true;
        }
        return false;
    }
}