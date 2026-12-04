import java.util.Scanner;

public class ChangeGradeOrSchedule
	{
		public static void ChangeGradeOrSchedule()
		{
			Scanner userIntInput = new Scanner (System.in);
			System.out.println("What would you like to do?");
			System.out.println("1) Change Grade");
			System.out.println("2) Change Schedulee");
			int decision = userIntInput.nextInt();
			if(decision == 1)
				{
					ChangeGrade();
				}
			else if(decision == 2)
				{
					ChangeSchedule();
				}
			else 
				{
				System.out.println("Please select a valid number.");
				ChangeGradeOrSchedule();
				}
		}

		private static void ChangeGrade()
			{
				Scanner userStringInput = new Scanner(System.in);
				System.out.println("Who's grade do you wish to change?");
				for (Student s : Txt.Directory) 
					{
				 System.out.print(s.getFirstName()+" ");
		            System.out.print(s.getLastName()+": ");
		            System.out.print(s.getPeriod1());
		            System.out.print(" "+ s.getGrade1()+", ");
		            System.out.print(s.getPeriod2());
		            System.out.print(" "+ s.getGrade2()+", ");
		            System.out.print(s.getPeriod3());
		            System.out.println(" "+ s.getGrade3());
					}	
				String chosenStudent = userStringInput.nextLine();
				for (Student s : Txt.Directory) 
				{
					if((s.getFirstName() + " " + s.getLastName()).equalsIgnoreCase(chosenStudent))
					{
						System.out.println("Which class grade do you want to change for " + s.getFirstName() + "?");
			            System.out.println("1) " + s.getPeriod1() + " (" + s.getGrade1() + ")");
			            System.out.println("2) " + s.getPeriod2() + " (" + s.getGrade2() + ")");
			            System.out.println("3) " + s.getPeriod3() + " (" + s.getGrade3() + ")");
			            String chosenClass = userStringInput.nextLine();
			            System.out.println("What is the new grade?");
			            String newGrade = userStringInput.nextLine();
			            
			            if(chosenClass.equalsIgnoreCase(s.getPeriod1()) || chosenClass.equals("1"))
				            {
				                s.setGrade1(newGrade);
				            }
			            else if(chosenClass.equalsIgnoreCase(s.getPeriod2()) || chosenClass.equals("2"))
				            {
				                s.setGrade2(newGrade);
				            }
			            else if(chosenClass.equalsIgnoreCase(s.getPeriod3()) || chosenClass.equals("3"))
				            {
				                s.setGrade3(newGrade);
				            }
			            else
				            {
				                System.out.println("Class not found.");
				                return;
				            }
			            System.out.println("Updated " + s.getFirstName() + "'s grades: " + 
			                s.getPeriod1() + " " + s.getGrade1() + ", " + 
			                s.getPeriod2() + " " + s.getGrade2() + ", " + 
			                s.getPeriod3() + " " + s.getGrade3());
			            System.out.println("Do you accept these changes?");
			            System.out.println("(Yes / No)");
			            String acceptChanges = userStringInput.nextLine();

			            if(acceptChanges.equalsIgnoreCase("yes"))
				            {
				                //return mainMenu();
				            }
			            else
				            {
				                System.out.println("Changes cancelled.");
				                ChangeGrade();
				                return;
				            }
					}
				}
				System.out.println("Student not found. Try again!");
				ChangeGrade();
				
			}

		private static void ChangeSchedule()
			{
				Scanner userStringInput = new Scanner(System.in);
				System.out.println("Who's schedule do you wish to change?");
				for (Student s : Txt.Directory) 
					{
					System.out.print(s.getFirstName()+" ");
		            System.out.print(s.getLastName()+": ");
		            System.out.print(s.getPeriod1());
		            System.out.print(" "+ s.getGrade1()+", ");
		            System.out.print(s.getPeriod2());
		            System.out.print(" "+ s.getGrade2()+", ");
		            System.out.print(s.getPeriod3());
		            System.out.println(" "+ s.getGrade3());
					}	
				String chosenStudent1 = userStringInput.nextLine();
				for (Student s : Txt.Directory)
					{
						
					if((s.getFirstName() + " " + s.getLastName()).equalsIgnoreCase(chosenStudent1))
						{
							System.out.println("Which class do you want to change for " + s.getFirstName() + "?");
				            System.out.println("1) " + s.getPeriod1() + "");
				            System.out.println("2) " + s.getPeriod2() + "");
				            System.out.println("3) " + s.getPeriod3() + "");
				            String chosenClass1 = userStringInput.nextLine();
				            System.out.println("What is the new class?");
				            String newClass = userStringInput.nextLine();
				            
				            if(chosenClass1.equalsIgnoreCase(s.getPeriod1()) || chosenClass1.equals("1"))
					            {
					                s.setPeriod1(newClass);
					            }
				            else if(chosenClass1.equalsIgnoreCase(s.getPeriod2()) || chosenClass1.equals("2"))
					            {
					                s.setPeriod2(newClass);
					            }
				            else if(chosenClass1.equalsIgnoreCase(s.getPeriod3()) || chosenClass1.equals("3"))
					            {
					                s.setPeriod3(newClass);
					            }
				            else
					            {
					                System.out.println("Class not found.");
					                return;
					            }
				            System.out.println("Updated " + s.getFirstName() + "'s schedules: " + 
					                s.getPeriod1() + ", " + 
					                s.getPeriod2() + ", " + 
					                s.getPeriod3());
					            System.out.println("Do you accept these changes?");
					            System.out.println("(Yes / No)");
					            String acceptChanges = userStringInput.nextLine();

					            if(acceptChanges.equalsIgnoreCase("yes"))
						            {
						                //return mainMenu();
						            }
					            else
						            {
						                System.out.println("Changes cancelled.");
						                ChangeSchedule();
						                return;
						            }
							}
						}
						System.out.println("Student not found. Try again!");
						ChangeGrade();
						
						
					}
			}
	
