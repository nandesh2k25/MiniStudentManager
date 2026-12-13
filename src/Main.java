import java.util.Scanner;
import java.util.List;

public class Main
{
	public static void main(String[] args)
	{
		StudentManager sm = new StudentManager();
		
		try(Scanner sc = new Scanner(System.in);)
		{
			boolean running = true;

			while(running)
			{
				display();

				System.out.println("Make a choice: ");
				String choice = sc.nextLine().trim();

				switch(choice){
					case "1":
						registerStudent(sc, sm);
						break;
					case "2":
						displayStudents(sm);
						break;
					case "0":
						System.out.println("Thank you for your service.");
						running = false;
						break;
					default:
						System.out.println("Invalid input");
				}	
				System.out.println();
			}

		}catch (Exception e)
		{
			System.out.println("error occoured: " + e.getMessage());
		}
	}

	public static void displayStudents(StudentManager sm)
	{
		List<Student> students = sm.getAllStudents();

		if(students.isEmpty())
		{
			System.out.println("No student registered yet.");
			return;
		}

		System.out.println("Registered Students: ");
		for(Student s: students)
		{
			System.out.println(s.getName());
		}
	}

	public static void registerStudent(Scanner sc, StudentManager sm)
	{
		System.out.println("Enter the name of student: ");
		String name = sc.nextLine();
		
		try
		{
			Student student = sm.registerStudent(name);

			System.out.println("Student registered successfully.");
			System.out.println(student);
		}catch(IllegalArgumentException e)
		{
			System.out.println(
				"Registration Failed." + e.getMessage()
			);
		}
	}

	public static void display()
	{
		System.out.println("=========================");
		System.out.println("    STUDENT MANAGER");
		System.out.println("=========================");

		System.out.println("1. Register student\n2. Display students\n0. Exit");
	}
}
