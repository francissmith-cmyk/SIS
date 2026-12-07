import java.util.Scanner;
public class sis 
{
	public static void main(String[] args) 

	{
		System.out.println("Test GPA: " + GPACalculator.calculateGPA("A", "B+", "A-"));
		mainMenu();
	
	}

	public static void mainMenu() {
	}
	private static void mainMenu1() {
		Scanner userIntInput = new Scanner (System.in);
		System.out.println("What would you like to do?");
		System.out.println("1) add or delete a student");
		System.out.println("2) change student grades/schedule");
		System.out.println("3) sort students");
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
		else 
			{
			System.out.println("Please select a valid number.");
			mainMenu1();
			}
	}
	private static void sortStudents() 
		{
		System.out.println("How would you like to sort the students?");
		System.out.println("1)Sort by last name");
		System.out.println("2)Sort by GPA");
		System.out.println("3)Sort by period ");
		sortStudent.sortStudent();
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
		System.out.println("What do you need to do?");
		System.out.println("1) Add student");
		System.out.println("2) Delete student");
		}
}
