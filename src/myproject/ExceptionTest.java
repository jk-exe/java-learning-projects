package myproject;
import java.util.Scanner;
public class ExceptionTest {
	public static int withdrawLimit = 4000;
	ExceptionTest(int a)throws ArithmeticException {
		System.out.println("Constructor calling ");
		//this.devide(a);
	}
	public void devide(int a)throws ArithmeticException  {
		int result = 10/a;
		System.out.println("Devide of given number is "+ result);
		
	}
	public void checkage()throws InvalidAgeException {
		Scanner sc = new Scanner(System.in);
		System.out.println("\n Enter Number\n");
		int n = sc.nextInt();
		if(n<18) {
			throw new InvalidAgeException("Age must be greater than 18");
		}
		System.out.println("Valid age");
	}
	public void checkSalary()  throws WithdrawException{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Amount to withdraw:\n");
		int amt = sc.nextInt();
		if(amt>withdrawLimit) {
			throw new WithdrawException("Withdraw Amount exceed limit ");
		}
		System.out.println("Processing Withdrawl:");
	}
	public static void main(String args[]) {
		try {
            ExceptionTest obj = new ExceptionTest(0);
            //obj.checkage();
            obj.checkSalary();
        }
        catch (Exception e) {
            System.out.println("Exception handled: "+e.getMessage());
        }
	}

}
