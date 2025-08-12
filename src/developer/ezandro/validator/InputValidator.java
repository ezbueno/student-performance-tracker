package developer.ezandro.validator;

import developer.ezandro.exception.StudentNotFoundException;
import developer.ezandro.model.Student;

import java.util.List;
import java.util.Scanner;

public class InputValidator {
    private final Scanner scanner;
    private final List<Student> students;

    public InputValidator(Scanner scanner, List<Student> students) {
        this.scanner = scanner;
        this.students = students;
    }

    public int validateOption(String inputOption) {
        if (inputOption.isEmpty()) {
            System.out.printf("ERROR: Option cannot be empty.%n");
            return -1;
        }

        int choice = Integer.parseInt(inputOption);

        if (choice < 1 || choice > 7) {
            System.out.printf("ERROR: Option must be between 1 and 7.%n");
            return -1;
        }

        return choice;
    }

    public String validateStudentName() {
        String name = "";
        boolean hasError = true;

        while (hasError) {
            System.out.print("Please enter the student's name: ");
            name = this.scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.printf("ERROR: Name cannot be empty.%n");
            } else {
                hasError = false;
            }
        }

        return name;
    }

    public String validateStudentEmail() {
        String email = "";
        boolean hasError = true;

        while (hasError) {
            System.out.print("Please enter the student's email: ");
            email = this.scanner.nextLine().trim();

            if (email.isEmpty()) {
                System.out.printf("ERROR: Email cannot be empty.%n");
            } else if (!email.matches(".+@.+")) {
                System.out.printf("Error: Email must have content before and after '@'.%n");
            } else {
                hasError = false;
            }
        }

        return email;
    }

    public Student validateStudentId() {
        String inputId = "";
        int id;

        while (true) {
            try {
                System.out.print("Enter student ID: ");
                inputId = this.scanner.nextLine().trim();

                while (inputId.isEmpty()) {
                    System.out.printf("ERROR: ID cannot be empty.%nEnter student ID: ");
                    inputId = this.scanner.nextLine().trim();
                }

                id = Integer.parseInt(inputId);

                Integer finalId = id;

                return this.students.stream()
                        .filter(s -> s.id().equals(finalId))
                        .findFirst()
                        .orElseThrow(() -> new StudentNotFoundException(
                                String.format("Student not found with ID: '%s'", finalId)
                        ));

            } catch (NumberFormatException _) {
                System.out.printf("ERROR: ID must be a valid value.%n");
            }
        }
    }
}