import java.util.Scanner;

public class Student {

    // Student Details
    private String studentName;
    private String rollNumber;

    // Academic Details
    private int numberOfSubjects;
    private int[] marks;

    // Read all student information
    public void readStudentDetails(Scanner scanner) {

        System.out.print("Enter Student Name : ");
        studentName = scanner.nextLine();

        System.out.print("Enter Roll Number  : ");
        rollNumber = scanner.nextLine();

        numberOfSubjects = InputValidator.readNumberOfSubjects(scanner);

        marks = new int[numberOfSubjects];

        System.out.println("\nEnter Marks (Out of 100)");
        System.out.println("------------------------");

        for (int i = 0; i < numberOfSubjects; i++) {
            marks[i] = InputValidator.readMarks(scanner, i + 1);
        }
    }

    // Getters

    public String getStudentName() {
        return studentName;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public int getNumberOfSubjects() {
        return numberOfSubjects;
    }

    public int[] getMarks() {
        return marks;
    }
}