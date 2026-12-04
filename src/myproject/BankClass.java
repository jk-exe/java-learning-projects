package myproject;
import java.util.Scanner;
public class BankClass {
	public static int balance = 10000;
	public int withdrawAmount(int amount)throws WithdrawException {
		int remaining = balance - amount;
		if(remaining < 0) {
			throw new WithdrawException("Insufficient Balance ! Available Balance is : "+Math.abs(balance) +" Left in account");
		}else {
			this.balance = remaining;
			System.out.println("Balance amount is :\n"+remaining);
			
		}
		return remaining;
	}
	public void checkAge(int age) throws MyRunTimeException {
		if(age<0)
			throw new MyRunTimeException("Age should not be negative");
	}
	public static void main(String args[]) {
	
			int start  = 1;
			BankClass bnk = new BankClass();
			Scanner sc  = new Scanner(System.in);
			System.out.println("Enter Age to check:\n");
			int age =  sc.nextInt();
			try {
				bnk.checkAge(age);
			}catch(Exception t) {
				System.out.println(t.getMessage());
				return;
			}
			do {
				try {
				System.out.println("Enter amount to withdraw");
				int amount = sc.nextInt();
				bnk.withdrawAmount(amount);
				System.out.println("Do you want to more withdrawl Press 1 for continue 2 for exit\n");
				int opt = sc.nextInt();
				if(opt==1) {
					start = 1;
				}else {
					start = 0;
				}}catch(Exception e) {
					System.out.println(e.getMessage());
				}
				finally {
					System.out.println("Withdrawl process completed");
				}
			}while(start>0);
		
		
	}

}

