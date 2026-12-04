package myproject;

public class ParentChildStarter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Child Obj = new Child();
		Parent Obj1=new Child();
		//Obj1.salary();
		Child Obj = (Child) Obj1;
		Obj.display();
		Child Obj2 = Obj;
		Obj2.display();
		Obj2 = null;
		System.out.println(Obj2);
		Obj=null;
		System.out.println(Obj);
		
		
	}
}
