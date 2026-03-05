package StudentManagement;
import java.util.Scanner;

public class StudentApp {

	public static void main(String[] args) {
		 
		Scanner sc = new Scanner(System.in);
		
		StudentService service = new StudentService();
		
		while(true) {
			System.out.println("----------Student Management-----------");
			System.out.println("1. Add Student");
			System.out.println("2. view Student");
			System.out.println("3. Delete Student");
			System.out.println("4. Exit");
			System.out.println("Enter a choice :");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("Enter a id :");
				int id = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter a name :");
				String name = sc.nextLine();
				System.out.println("Enter a age :");
				int age = sc.nextInt();
				
				Student s = new Student(id,name,age);
				service.addstudent(s);
				break;
				
			case 2:
				service.viewstudent();
				break;
			case 3:
				System.out.println("Enter a id to Delete");
				int stu_id = sc.nextInt();
				service.deletestudent(stu_id);
				break;
			case 4:
				System.out.println("Thank you");
				System.exit(0);
			}
		}

	}

}
