package myproject;

public class Developer extends Employee implements Workable {
	
	Developer(String name,int salary,String designation){
		super(name,salary,designation);
	}
	public void work() {
		System.out.println("Developers do coding");
	}
	public void meeting() {
		System.out.println("Developer do meeting");
	}

}
