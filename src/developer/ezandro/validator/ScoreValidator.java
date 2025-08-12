package developer.ezandro.validator;

import developer.ezandro.exception.StudentNotFoundException;
import developer.ezandro.model.Score;
import developer.ezandro.model.Student;
import developer.ezandro.model.Subject;
import java.util.Scanner;

public class ScoreValidator {
    private final Scanner scanner;

    public ScoreValidator(Scanner scanner) {
        this.scanner = scanner;
    }

    public Score validateScore(Student student) {
        Subject subject;
        double score;

        while (true) {
            try {
                System.out.print("Enter subject name: ");
                String name = this.scanner.nextLine().trim();

                while (name.isEmpty()) {
                    System.out.printf("ERROR: SUBJECT NAME cannot be empty.%nEnter subject name: ");
                    name = this.scanner.nextLine().trim();
                }

                subject = new Subject(name);
                break;
            } catch (StudentNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.print("Enter score (0-100): ");
                String inputScore = this.scanner.nextLine().trim();

                while (inputScore.isEmpty()) {
                    System.out.printf("ERROR: SCORE cannot be empty.%nEnter score (0-100): ");
                    inputScore = this.scanner.nextLine().trim();
                }

                score = Double.parseDouble(inputScore);

                while (score < 0 || score > 100) {
                    System.out.printf("ERROR: Score must be between 0 and 100.%nEnter score (0-100): ");
                    inputScore = this.scanner.nextLine().trim();
                    score = Double.parseDouble(inputScore);
                }

                break;
            } catch (NumberFormatException _) {
                System.out.printf("ERROR: Score must be a numeric value between 0 and 100 (e.g., 85.5).%n");
            }
        }

        return new Score(student, subject, score);
    }
}