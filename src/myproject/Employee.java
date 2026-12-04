package myproject;

public abstract class Employee {
	int salary;
	String name;
	String designation;
	Employee(String name,int salary, String designation){
		this.name = name;
		this.salary=salary;
		this.designation=designation;
	}
	public void showDetails() {
		System.out.println("Designation : "+this.designation);
		System.out.println("Name of the Employee is : " + this.name);
		System.out.println("Salary of the Employee is : " + this.salary+"\n");
	}

}
