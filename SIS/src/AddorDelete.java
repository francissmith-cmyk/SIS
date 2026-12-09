import java.util.Scanner;
public class AddorDelete 
{
	public static void addStudent() 
	{
		Scanner input = new Scanner(System.in);
		System.out.print("Enter first name: ");
		String fn = input.nextLine();
		System.out.print("Enter last name: ");
		String ln = input.nextLine();
		System.out.print("Enter Period 1 class: ");
		String p1 = input.nextLine();
		System.out.print("Enter Period 1 grade: ");
		String g1 = input.nextLine();
		System.out.print("Enter Period 2 class: ");
		String p2 = input.nextLine();
		System.out.print("Enter Period 2 grade: ");
		String g2 = input.nextLine();
		System.out.print("Enter Period 3 class: ");
		String p3 = input.nextLine();
		System.out.print("Enter Period 3 grade: ");
		String g3 = input.nextLine();
		Student newStudent = new Student(fn, ln, p1, g1, p2, g2, p3, g3);
		Txt.Directory.add(newStudent);
		System.out.println(fn + " " + ln + " added!");
	}
		public static void deleteStudent() 
		{
			Scanner input = new Scanner(System.in);
			System.out.println("Which student would you like to delete?");
			for (int i = 0; i < Txt.Directory.size(); i++) 
			{
				Student s = Txt.Directory.get(i);
				System.out.println((i + 1) + ". " + s.getFirstName() + " " + s.getLastName());
			}
			int choice = input.nextInt() - 1;
			if (choice >= 0 && choice < Txt.Directory.size()) 
			{
				Student removed = Txt.Directory.remove(choice);
				System.out.println(removed.getFirstName() + " " + removed.getLastName() + " has been deleted.");
			} 
			else 
			{
				System.out.println("Invalid student number.");
			}
		}
	}
