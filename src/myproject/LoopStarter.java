package myproject;
import java.util.Scanner;
public class LoopStarter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("\n Enter Number\n");
		int n = sc.nextInt();
		System.out.println("\nEnter Second Number\n");
		int m = sc.nextInt();
	    Loop Obj = new Loop(n,m);
	   System.out.println("Sum of given numbers are \n"+Obj.add());
	   System.out.println("Sub of given numbers are \n"+Obj.sub());
	   System.out.println("Multiply of given numbers are \n"+Obj.mul());
	   System.out.println("Division of given numbers are \n"+Obj.divide());
	}

}
