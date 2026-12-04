package myproject;

public class Manager extends Employee implements Workable {
	Manager(String name,int salary,String designation){
		super(name,salary,designation);
	}
	public void work() {
		System.out.println("Managers manages Project");
	}
	public void meeting() {
		System.out.println("Managers do meeting");
	}

}
