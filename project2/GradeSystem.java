public class GradeSystem {

    // Returns grade based on average percentage
    public static String getGrade(double percentage) {

        if (percentage >= 90) {
            return "A+";
        } 
        else if (percentage >= 80) {
            return "A";
        } 
        else if (percentage >= 70) {
            return "B";
        } 
        else if (percentage >= 60) {
            return "C";
        } 
        else if (percentage >= 50) {
            return "D";
        } 
        else {
            return "F";
        }
    }

    // Returns Pass or Fail
    public static String getResult(double percentage) {

        if (percentage >= 40) {
            return "PASS";
        }

        return "FAIL";
    }
}