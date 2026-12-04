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
		Scanner userIntInput = new Scanner(System.in);
		Scanner userStringInput = new Scanner(System.in);
		boolean isChanging = true;
		while (isChanging)
			{
			System.out.println("What do you want to change?");
			System.out.println("1) Student grade");
			System.out.println("2) Student schedule");
			int change = userIntInput.nextInt();
			if(change == 1)
				{
					System.out.println("Which students grade would you like to change?");
					System.out.print("(1) Lisa Jenkins" +
						            "(2) Paul Rodriguez" +
						            "(3) Liz Smith" +
						            "(4) Becky Collins" +
						            "(5) Mark Adams" +
						            "(6) Racquel Lincoln" +
						            "(7) J.J. Kendricks" +
						            "(8) Jared Paulson" +
						            "(9) Kelly Nguyen" +
						            "(10) Bobby Lang" +
						            "(11) Jennifer Martin" +
						            "(12) Lissa Martinez" +
						            "(13) Andy Cooper" +
						            "(14) Rita Morovsky" +
						            "(15) Kia Harner" +
						            "(16) Jack Foster" +
						            "(17) Rob Harrington" +
						            "(18) Bella DuBois" +
						            "(19) Gabe Wright" +
						            "(20) Tom Kavanaugh" +
						            "(21) Terri Casey" +
						            "(22) Luke LaGrange" +
						            "(23) Kari Henderson" +
						            "(24) Henry Li");
					int studentGrade = userIntInput.nextInt();
					if(studentGrade == 1)
						{
							
						}
				}
			else if(change == 2)
				{
					System.out.println("Which students grade would you like to change?");
					System.out.print("1) Lisa Jenkins" +
						            "2) Paul Rodriguez" +
						            "3) Liz Smith" +
						            "4) Becky Collins" +
						            "5) Mark Adams" +
						            "6) Racquel Lincoln" +
						            "7) J.J. Kendricks" +
						            "8) Jared Paulson" +
						            "9) Kelly Nguyen" +
						            "10) Bobby Lang" +
						            "11) Jennifer Martin" +
						            "12) Lissa Martinez" +
						            "13) Andy Cooper" +
						            "14) Rita Morovsky" +
						            "15) Kia Harner" +
						            "16) Jack Foster" +
						            "17) Rob Harrington" +
						            "18) Bella DuBois" +
						            "19) Gabe Wright" +
						            "20) Tom Kavanaugh" +
						            "21) Terri Casey" +
						            "22) Luke LaGrange" +
						            "23) Kari Henderson" +
						            "24) Henry Li");
					int studentSchedule = userIntInput.nextInt();
					if(studentSchedule == 1)
						{
							
						}
				}
			else
				{
					System.out.println("Invalid");
					isChanging = true;
				}
			}
		}
	private static void addOrDelete() 
		{
		System.out.println("What do you need to do?");
		System.out.println("1) Add student");
		System.out.println("2) Delete student");
		}
}
