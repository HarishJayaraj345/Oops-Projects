package EmployeeManagement;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		EmployeService service = new EmployeService();
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
		System.out.println("---------Employee Management-----------");
		System.out.println("1.Add employee");
		System.out.println("2.show all Details");
		System.out.println("3.Sort employee");
		
		System.out.println("Enter your choice :");
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1:
			System.out.println("Enter a id :");
			int id = sc.nextInt();
			sc.nextLine();
			System.out.println("Enter a name :");
			String name = sc.nextLine();
			System.out.println("Enter a designation :");
			String designation = sc.nextLine();
			System.out.println("Enter a salary :");
			double salary = sc.nextDouble();
			sc.nextLine();
			Employe employe = new Employe(id,name,designation,salary);
			service.AddEmploye(employe);
			System.out.println(" Employee successfully Added ☑️");
			break;
			
		case 2:
			System.out.println("---Employee All Details---");
			service.viewEmployee();
			break;
			
		case 3:
			service.employeeSort(sc);
			break;
			
		default :
			System.out.println("Invalid Option !");
		}	

	 }
	}
}
