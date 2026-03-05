package StudentManagement;

public class StudentService {
	
	StudentDOA dao = new StudentDOA();
	
	public void addstudent(Student s) {
		dao.addStudent(s);
	}
	
	public void viewstudent() {
		dao.viewStudent();
	}
	
	public void deletestudent(int id) {
		dao.deleteStudent(id);
	}

}
