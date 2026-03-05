package EmployeeManagement;

public class Employe {
	private int id;
	private String name;
	private String degination;
	private double salary;
	
	public Employe(int id, String name, String degination, double salary) {
		this.id = id;
		this.name = name;
		this.degination = degination;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDegination() {
		return degination;
	}

	public void setDegination(String degination) {
		this.degination = degination;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	
}
