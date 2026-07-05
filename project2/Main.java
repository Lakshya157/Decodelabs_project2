import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Utils.printWelcomeBanner();

        boolean continueProgram = true;

        while (continueProgram) {

            Student student = new Student();

            System.out.println("\nEnter Student Details");
            System.out.println("---------------------");

            student.readStudentDetails(scanner);

            GradeCalculator calculator = new GradeCalculator(student);

            calculator.calculateResult();

            Utils.clearScreen();

            Utils.printWelcomeBanner();

            calculator.printReport();

            continueProgram = Utils.askToContinue(scanner);
        }

        System.out.println();
        System.out.println("==========================================");
        System.out.println(" Thank you for using Grade Calculator");
        System.out.println("==========================================");

        scanner.close();
    }
}