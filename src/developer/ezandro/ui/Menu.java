package developer.ezandro.ui;

import developer.ezandro.exception.StudentNotFoundException;
import developer.ezandro.model.Score;
import developer.ezandro.model.Student;
import developer.ezandro.model.StudentAverage;
import developer.ezandro.ui.display.MenuDisplay;
import developer.ezandro.util.ScoreChecker;
import developer.ezandro.util.StudentChecker;
import developer.ezandro.validator.InputValidator;
import developer.ezandro.validator.ScoreValidator;

import java.util.*;
import java.util.stream.Stream;

public class Menu {
    private final Scanner scanner = new Scanner(System.in);
    private final List<Student> students = new ArrayList<>();
    private final Map<Student, List<Score>> studentScores = new HashMap<>();
    private final MenuDisplay display = new MenuDisplay();
    private final InputValidator validator = new InputValidator(this.scanner, this.students);
    private final ScoreValidator scoreValidator = new ScoreValidator(this.scanner);

    private Menu() {
    }

    public static void displayMenu() {
        new Menu().start();
    }

    private void start() {
        while (true) {
            this.display.printMenuOptions();
            try {
                String inputOption = this.scanner.nextLine().trim();
                int choice = this.validator.validateOption(inputOption);

                if (choice == 7) {
                    this.display.exitProgram();
                    break;
                } else if (choice != -1) {
                    this.chosenOption(choice);
                }

            } catch (NumberFormatException _) {
                System.out.printf("ERROR: Option must be a valid number between 1 and 7.%n");
            }
        }
    }

    private void chosenOption(int choice) {
        switch (choice) {
            case 1 ->
                    this.createStudent();
            case 2 ->
                    this.listAllStudents();
            case 3 ->
                    this.registerScore();
            case 4 ->
                    this.viewStudentScores();
            case 5 ->
                    this.calculateAverageScores();
            case 6 ->
                    this.showStudentsWithHighestAndLowestAverageScores();
            default ->
                    throw new IllegalStateException("Unexpected option: " + choice);
        }
    }

    private void createStudent() {
        String name = this.validator.validateStudentName();
        String email = this.validator.validateStudentEmail();

        Student student = new Student(name, email);
        this.students.add(student);

        System.out.printf("%nStudent was created successfully!%n");
        System.out.println(student);
    }

    private void listAllStudents() {
        if (StudentChecker.hasNoStudentsRegistered(this.students)) {
            return;
        }

        System.out.printf("%n=== List of Students ===%n");

        this.students.forEach(student ->
                System.out.printf("""
                        ID: %s
                        Name: %s
                        Email: %s%n
                        """, student.id(), student.name(), student.email())
        );
    }

    private void registerScore() {
        Student student;

        if (StudentChecker.hasNoStudentsRegistered(this.students)) {
            return;
        }

        System.out.printf("%n--- Register Score ---%n");
        System.out.printf("=== Select a Student ===%n");
        this.students.forEach(System.out::println);

        try {
            student = this.validator.validateStudentId();
        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
            return;
        }

        if (student == null) {
            System.out.println("Invalid ID! Returning to menu.");
            return;
        }

        Score score = this.scoreValidator.validateScore(student);

        this.studentScores.computeIfAbsent(student, s -> new ArrayList<>()).add(score);

        System.out.printf("%nScore registered successfully!%n");

        System.out.printf("%n=== Registered Score ===%n");
        System.out.printf("Student: %s%n", student.name());
        System.out.printf("Subject: %s%n", score.subject().name());
        System.out.printf("Score: %.2f%n", score.score());
    }

    private void viewStudentScores() {
        if (ScoreChecker.hasNoScoresRegistered(this.studentScores)) {
            return;
        }

        System.out.printf("%n=== Student Scores ===%n");

        for (Map.Entry<Student, List<Score>> entries : this.studentScores.entrySet()) {
            System.out.printf("Student: %s%n", entries.getKey().name());

            List<Score> scores = entries.getValue();

            for (Score score : scores) {
                System.out.printf("Subject: %s%n", score.subject().name());
                System.out.printf("Score: %.2f%n", score.score());
            }

            System.out.println();
        }
    }

    private void calculateAverageScores() {
        if (ScoreChecker.hasNoScoresRegistered(this.studentScores)) {
            return;
        }

        System.out.printf("%n=== Average Scores ===%n");

        for (Map.Entry<Student, List<Score>> entries : this.studentScores.entrySet()) {
            List<Score> scores = entries.getValue().stream()
                    .filter(score -> score.score() >= 0.0)
                    .toList();

            if (!scores.isEmpty()) {
                double average = scores.stream()
                        .mapToDouble(Score::score)
                        .average()
                        .orElse(0.0);

                System.out.printf("Student: %s%n", entries.getKey().name());
                System.out.printf("Average: %.2f%n%n", average);
            }
        }

        List<Student> studentsWithoutScores = this.students.stream()
                .filter(s -> !this.studentScores.containsKey(s))
                .toList();

        if (!studentsWithoutScores.isEmpty()) {
            System.out.printf("=== Students without scores ===%n");
            studentsWithoutScores.forEach(s ->
                    System.out.printf("Student: %s%n", s.name())
            );
        }
    }

    private void showStudentsWithHighestAndLowestAverageScores() {
        if (ScoreChecker.hasNoScoresRegistered(this.studentScores)) {
            return;
        }

        System.out.printf("%n===== Highest and Lowest Average Scores =====%n");

        Optional<StudentAverage> highestAverage = this.findStudentWithHighestAverage();
        highestAverage.ifPresent(studentAverage -> {
            System.out.println("Highest Average Score:");
            System.out.println("Student ID: " + studentAverage.student().id());
            System.out.println("Name: " + studentAverage.student().name());
            System.out.printf("Average Score: %.2f%n%n", studentAverage.average());
        });

        Optional<StudentAverage> lowestAverage = this.findStudentWithLowestAverage();
        lowestAverage.ifPresent(studentAverage -> {
            System.out.println("Lowest Average Score:");
            System.out.println("Student ID: " + studentAverage.student().id());
            System.out.println("Name: " + studentAverage.student().name());
            System.out.printf("Average Score: %.2f%n", studentAverage.average());
        });
    }

    private Optional<StudentAverage> findStudentWithHighestAverage() {
        return this.studentGradesStream()
                .max(Comparator.comparingDouble(StudentAverage::average));
    }

    private Optional<StudentAverage> findStudentWithLowestAverage() {
        return this.studentGradesStream()
                .min(Comparator.comparingDouble(StudentAverage::average));
    }

    private Stream<StudentAverage> studentGradesStream() {
        return this.studentScores.entrySet()
                .stream()
                .map(entry -> {
                    Student student = entry.getKey();
                    double average = entry.getValue()
                            .stream()
                            .mapToDouble(Score::score)
                            .average()
                            .orElse(0.0);
                    return new StudentAverage(student, average);
                });
    }
}