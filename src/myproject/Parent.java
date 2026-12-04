package myproject;

public class Parent {
	int baseSalary = 12000;
	Parent(){
		System.out.println("Parent constructor running");
	}
 public void salary() {
	 System.out.println("parent function running "+this.baseSalary);
 }
}
