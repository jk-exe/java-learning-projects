package myproject;

public class Child extends Parent {
	int baseSalary = 8000;
	Child(){
		System.out.println("Child constructor running");
	}
	public void salary() {
		System.out.println("child function called "+ this.baseSalary);
	}
	public void useParent() {
		System.out.println("calling parent dierctly");
		super.salary();
	}
	public void display() {
		System.out.println("this is child function only");
	}

}
