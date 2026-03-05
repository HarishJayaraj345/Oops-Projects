package StudentManagement;

import java.util.ArrayList;

public class StudentDOA {
	
	private ArrayList<Student> std = new ArrayList<>();
	
	public void addStudent(Student member) { //add
		std.add(member);
		System.out.println("Student added Successfully");
	}
	
	public void viewStudent() { //view
		int count =1;
		System.out.println("All Student Details");
		for(Student s:std) {
			System.out.println(count++ +". id : "+s.getId() +" name : "+s.getName()+ " age : "+s.getAge());
		}
	}
	
	public void deleteStudent(int id) { //delete
		for(int i=0;i<std.size();i++) {
			
			Student s = std.get(i);
			if(s.getId() == id) {
				std.remove(i);
				System.out.println("Student Deleted");
				return;
			}
		}
		System.out.println("Student not found");
		
	}


}
