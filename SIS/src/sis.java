import java.io.IOException;
import java.util.Scanner;
public class sis 
{
	public static void main(String[] args) 
	{
		Txt.main(args); 
		mainMenu1();
	}
	private static void mainMenu1() {
		Scanner userIntInput = new Scanner(System.in);
		System.out.println("What would you like to do?");
		System.out.println("1) add or delete a student");
		System.out.println("2) change student grades/schedule");
		System.out.println("3) sort students");
		System.out.println("4) view students");
		System.out.println("5) quit");
		int decision = userIntInput.nextInt();
		
		if(decision == 1)
		{
			addOrDelete();
		}
		else if(decision == 2)
		{
			ChangeGradeOrSchedule.ChangeGradeOrSchedule();
		}
		else if(decision == 3)
		{
			sortStudents();
		}
		else if(decision == 4)
		{
			for (Student s : Txt.Directory) 
			{
			    System.out.println(
			        s.getFirstName() + " " + s.getLastName() + " | " +
			        s.getPeriod1() + ": " + s.getGrade1() + ", " +
			        s.getPeriod2() + ": " + s.getGrade2() + ", " +
			        s.getPeriod3() + ": " + s.getGrade3()
			    );
			    System.out.println();
			}
			mainMenu1();
		}
		else if(decision == 5)
		{
			System.out.println("See you later!");
			System.exit(0);
		}
		else 
		{
			System.out.println("Please select a valid number.");
			mainMenu1();
		}
	}
	private static void sortStudents() 
	{
		Txt.Directory = sortStudents.sortStudent(Txt.Directory);
		System.out.println("Successfully sorted students.");
		mainMenu1();
	}
	private static void changeGradeorSchedule() 
		{
		// fyi I started working on the class ChangeGradeOrSchedule and probably will delete all this code or move the code over to here ~ Favian
		
		System.out.println("What do you want to change?");
		System.out.println("1) Student grade");
		System.out.println("2) Student schedule");
		
		}
	private static void addOrDelete() 
	{
		Scanner userIntInput = new Scanner(System.in);
		System.out.println("What do you need to do?");
		System.out.println("1) Add student");
		System.out.println("2) Delete student");
		int decision = userIntInput.nextInt();
		if (decision == 1) 
		{
			AddorDelete.addStudent();
			mainMenu1();
		} 
		else 
		{
			AddorDelete.deleteStudent();
			mainMenu1();
		}
	}
}
