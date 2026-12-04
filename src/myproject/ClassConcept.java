package myproject;

public class ClassConcept {

	static int z = 5;
	int k=0;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	}
	ClassConcept(int x){
		this.k=x;
		System.out.println("constructor call");
	}
	static {
		ClassConcept cp = new ClassConcept(8);
		cp.show();
		System.out.println(z+" this variable is static");
		System.out.println("static block called automatically with class variable "+ClassConcept.z);
	}
	static void printname() {
		System.out.println("this name is print");
	}
	void show() {
		System.out.println("this is called from static block");
	}

}
