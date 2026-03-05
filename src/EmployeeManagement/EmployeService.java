package EmployeeManagement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class EmployeService {

	private List<Employe> list = new ArrayList<>();

	void AddEmploye(Employe emp) {                               //add
		list.add(emp);
	}

	void viewEmployee() {                                        //view
		int count = 1;
		for (Employe emp : list) {
			System.out.println(count++ + ".ID :" + emp.getId() + " NAME :" + emp.getName() + " DESGINATION :"
					+ emp.getDegination() + " SALARY :" + emp.getSalary());
		}
	}
	
	void employeeSort(Scanner sc) {                               //sort
		System.out.println("1.Sort employee as ID");
		System.out.println("2.Sort employee as NAME");
		System.out.println("3.Sort employee as SALARY");

		System.out.println("Enter your choice :");
		int choice = sc.nextInt();

		switch (choice) {
		case 1:
			idSort();
			break;
		case 2:	
			namesort();
			break;
		case 3:
			salarySort();
            break;
		
		default :
			System.out.println("Invalid choice");
		}

	}
	
	// id sort 
	
	void idSort() {
		for(int i=0;i<list.size();i++) {
			for(int j=i+1;j<list.size();j++) {
				if(list.get(i).getId()>list.get(j).getId()) {
					Collections.swap(list, i, j);
				}
			}
		}
		for(Employe e :list) {
			System.out.println("iD :"+e.getId()+" Name : "+e.getName()+" Designation :"+e.getDegination()+" salary :"+e.getSalary());
		}
		
	}
	// name sort 
	void namesort() {
		for(int i=0;i<list.size();i++) {
			for(int j=i+1;j<list.size();j++) {
				if (list.get(i).getName().compareTo(list.get(j).getName()) > 0) {
					Collections.swap(list, i, j);
				}
			}
		}
		for(Employe e :list) {
			System.out.println("iD :"+e.getId()+" Name : "+e.getName()+" Designation :"+e.getDegination()+" salary :"+e.getSalary());
		}
		
	}
	// salary sort 
	void salarySort() {
	for(int i=0;i<list.size();i++) {
		for(int j=i+1;j<list.size();j++) {
			if(list.get(i).getSalary()>list.get(j).getSalary()) {
				Collections.swap(list, i, j);
			}
		}
	}
	for(Employe e :list) {
		System.out.println("iD :"+e.getId()+" Name : "+e.getName()+" Designation :"+e.getDegination()+" salary :"+e.getSalary());
	  }
	}

	

}
