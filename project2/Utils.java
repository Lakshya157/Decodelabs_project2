import java.util.Scanner;

public class Utils {

    // Welcome Banner
    public static void printWelcomeBanner() {

        System.out.println("==================================================");
        System.out.println("          STUDENT GRADE CALCULATOR");
        System.out.println("==================================================");
        System.out.println("      DecodeLabs Java Programming Project");
        System.out.println("==================================================");
    }

    // Creates some blank lines to make the output cleaner
    public static void clearScreen() {

        for (int i = 0; i < 20; i++) {
            System.out.println();
        }
    }

    // Ask user whether to calculate another student's result
    public static boolean askToContinue(Scanner scanner) {

        while (true) {

            System.out.print("\nDo you want to calculate another result? (Y/N): ");

            String choice = scanner.nextLine().trim().toUpperCase();

            if (choice.equals("Y") || choice.equals("YES")) {
                return true;
            }

            if (choice.equals("N") || choice.equals("NO")) {
                return false;
            }

            System.out.println("Please enter Y or N.");
        }
    }
}