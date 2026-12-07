import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class sortStudents
{
	public static void sortStudent(ArrayList<Student> students)
	{
		Scanner userIntInput = new Scanner(System.in);
		System.out.println("How would you like to sort the student?");
		System.out.println("1. Last name");
		System.out.println("2. GPA");
		System.out.println("3. Period");
		int decision = userIntInput.nextInt();

		if (decision == 1)
		{
			sortByLastName(students);
		}
		else if (decision == 2)
		{
			sortByGPA(students);
		}
		else if (decision == 3)
		{
			sortByPeriod(students);
		}
	}

	private static void sortByLastName(ArrayList<Student> students)
	{
		Collections.sort(students, new Comparator<Student>() {
			public int compare(Student s1, Student s2) {
				return s1.getLastName().compareToIgnoreCase(s2.getLastName());
			}
		});
		for (Student s : students)
		{
			System.out.println(s);
		}
	}

	private static void sortByGPA(ArrayList<Student> students)
	{
		Collections.sort(students, new Comparator<Student>() {
			public int compare(Student s1, Student s2) {
				return Double.compare(s2.getGpa(), s1.getGpa());
			}
		});
		for (Student s : students)
		{
			System.out.println(s);
		}
	}

	private static void sortByPeriod(ArrayList<Student> students)
	{
		Collections.sort(students, new Comparator<Student>() {
			public int compare(Student s1, Student s2) {
				return s1.getPeriod().compareTo(s2.getPeriod());
			}
		});
		for (Student s : students)
		{
			System.out.println(s);
		}
	}
