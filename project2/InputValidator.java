import java.util.Scanner;

public class InputValidator {

    // Read number of subjects
    public static int readNumberOfSubjects(Scanner scanner) {

        int numberOfSubjects;

        while (true) {

            System.out.print("Enter Number of Subjects : ");

            try {

                numberOfSubjects = Integer.parseInt(scanner.nextLine());

                if (numberOfSubjects > 0) {
                    return numberOfSubjects;
                }

                System.out.println("Number of subjects must be greater than 0.");

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    // Read marks for each subject
    public static int readMarks(Scanner scanner, int subjectNumber) {

        int marks;

        while (true) {

            System.out.print("Marks of Subject " + subjectNumber + " : ");

            try {

                marks = Integer.parseInt(scanner.nextLine());

                if (marks >= 0 && marks <= 100) {
                    return marks;
                }

                System.out.println("Marks should be between 0 and 100.");

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter numeric marks.");
            }
        }
    }
}