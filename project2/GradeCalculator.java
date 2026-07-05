public class GradeCalculator {

    private Student student;

    private int totalMarks;
    private double averagePercentage;
    private int highestMarks;
    private int lowestMarks;
    private String grade;
    private String result;

    // Constructor
    public GradeCalculator(Student student) {
        this.student = student;
    }

    // Main calculation method
    public void calculateResult() {

        int[] marks = student.getMarks();

        totalMarks = 0;
        highestMarks = marks[0];
        lowestMarks = marks[0];

        for (int mark : marks) {

            totalMarks += mark;

            if (mark > highestMarks) {
                highestMarks = mark;
            }

            if (mark < lowestMarks) {
                lowestMarks = mark;
            }
        }

        averagePercentage = (double) totalMarks / student.getNumberOfSubjects();

        grade = GradeSystem.getGrade(averagePercentage);

        result = GradeSystem.getResult(averagePercentage);
    }

    // Print complete report
    public void printReport() {

        System.out.println();
        System.out.println("==============================================");
        System.out.println("              STUDENT REPORT CARD");
        System.out.println("==============================================");

        System.out.println("Student Name      : " + student.getStudentName());
        System.out.println("Roll Number       : " + student.getRollNumber());

        System.out.println("----------------------------------------------");
        System.out.println("Subject Wise Marks");
        System.out.println("----------------------------------------------");

        int[] marks = student.getMarks();

        for (int i = 0; i < marks.length; i++) {
            System.out.printf("Subject %-2d : %d%n", i + 1, marks[i]);
        }

        System.out.println("----------------------------------------------");

        System.out.println("Number of Subjects : " + student.getNumberOfSubjects());
        System.out.println("Total Marks        : " + totalMarks + " / " + (student.getNumberOfSubjects() * 100));
        System.out.printf("Average Percentage : %.2f%%\n", averagePercentage);
        System.out.println("Highest Marks      : " + highestMarks);
        System.out.println("Lowest Marks       : " + lowestMarks);
        System.out.println("Grade              : " + grade);
        System.out.println("Result             : " + result);

        System.out.println("==============================================");
    }
}