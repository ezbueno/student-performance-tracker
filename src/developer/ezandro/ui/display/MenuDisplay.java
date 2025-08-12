package developer.ezandro.ui.display;

public class MenuDisplay {
    public void printMenuOptions() {
        System.out.print("""
                
                 === Student Performance Tracker ===
                 [1] Register new student
                 [2] List registered students
                 [3] Register score for student
                 [4] View student scores
                 [5] Calculate average scores
                 [6] Show students with highest and lowest average scores
                 [7] Exit
                
                Choose an option:\s""");
    }

    public void exitProgram() {
        System.out.println("""
                
                === Program terminated ===
                Thank you for using Student Performance Tracker.
                """);
    }
}