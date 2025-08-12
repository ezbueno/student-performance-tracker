package developer.ezandro.util;

import developer.ezandro.model.Score;
import developer.ezandro.model.Student;
import java.util.List;
import java.util.Map;

public class ScoreChecker {
    private ScoreChecker() {
    }

    public static boolean hasNoScoresRegistered(Map<Student, List<Score>> studentGrades) {
        if (studentGrades.isEmpty()) {
            System.out.printf("No scores registered yet. Please register a score first (option [3]).%n");
            return true;
        }
        return false;
    }
}