package library;

abstract class User {
	
	protected String name;
	protected String userid;
	
	public User(String name,String userid) {
		this.name =name;
		this.userid = userid;
	}
	
	public String getname() {
		return name;
	}
	
	public abstract void displayInfo();

}

class Student extends User{

	public Student(String name, String userid) {
		super(name, userid);
		
	}

	//override
	public void displayInfo() {
		System.out.println("Student name :"+name + "id :"+userid);
		
	}
	
}

class Teacher extends User{

	public Teacher(String name, String userid) {
		super(name, userid);
		
	}

	//override
	public void displayInfo() {
		System.out.println("teacher name :"+name + "id :"+userid);
		
	}
	
}
