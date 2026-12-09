
public class GPACalculator {


    public static double getGradePoints(String grade) {
        switch (grade.toUpperCase()) {
        	case "A+": return 4.3;
            case "A":  return 4.0;
            case "A-": return 3.7;
            case "B+": return 3.3;
            case "B":  return 3.0;
            case "B-": return 2.7;
            case "C+": return 2.3;
            case "C":  return 2.0;
            case "C-": return 1.7;
            case "D+": return 1.3;
            case "D":  return 1.0;
            case "D-": return 0.7;
            default:   return 0.0; // Handles "F" or anything else
        }
    }

    // Calculates the GPA for a student's 3 classes
    public static double calculateGPA(String grade1, String grade2, String grade3) {
        double total = getGradePoints(grade1) + getGradePoints(grade2) + getGradePoints(grade3);
        return total / 3.0;
        
    }
   

  
}