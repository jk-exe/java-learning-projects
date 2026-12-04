package myproject;
import java.util.Scanner;

public class Condition {
	int num = 0;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Condition Obj = new Condition();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number To Check\n");
		int num = sc.nextInt();
		int s = Obj.even(num);
		if(s==1) {
			System.out.println(num +" is Even");
		}else {
			System.out.println(num +" is Odd");
		}
		
	}
	public int even(int n) {
		if(n%2==0) {
			return 1;
		}
		return 0;
	}
	pub
	

}
