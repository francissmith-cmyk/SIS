import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
public class sortStudents
{
	public static ArrayList<Student> sortStudent(ArrayList<Student> students)
	{
		ArrayList<Student> newStudents = new ArrayList<>(students);
		Scanner userIntInput = new Scanner(System.in);
		System.out.println("How would you like to sort the student?");
		System.out.println("1. Last name");
		System.out.println("2. GPA");
		System.out.println("3. Period");
		int decision = userIntInput.nextInt();

		if (decision == 1)
		{
			sortByLastName(newStudents);
		}
		else if (decision == 2)
		{
			sortByGPA(newStudents);
		}
		else if (decision == 3)
		{
			sortByPeriod(newStudents);
		}

		return newStudents;
	}

	private static void sortByLastName(ArrayList<Student> students)
	{
		Collections.sort(students, new Comparator<Student>() {
			public int compare(Student s1, Student s2) {
				return s1.getLastName().compareToIgnoreCase(s2.getLastName());
			}
		});
	}

	private static void sortByGPA(ArrayList<Student> students)
	{
		Collections.sort(students, new Comparator<Student>() {
			public int compare(Student s1, Student s2) {
				return Double.compare(
					GPACalculator.calculateGPA(s1.getGrade1(), s1.getGrade2(), s1.getGrade3()),
					GPACalculator.calculateGPA(s2.getGrade1(), s2.getGrade2(), s2.getGrade3())
				);
			}
		});
	}
	private static void sortByPeriod(ArrayList<Student> students)
	{
		Collections.sort(students, new Comparator<Student>() {
			public int compare(Student s1, Student s2) {
				return s1.getPeriod1().compareTo(s2.getPeriod1());
			}
		});
	}
	}