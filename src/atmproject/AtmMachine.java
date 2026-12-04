package atmproject;
import java.util.Scanner;
public class AtmMachine {
	Scanner sc;
	AtmMachine() {
        sc = new Scanner(System.in);
    }
	public static String pin="123456";
	public static int Balance=12000;
	public boolean verfied=false;
	public int totalAttempt=3;
	public String RED = "\u001B[31m";
    public String GREEN = "\u001B[32m";
    //public //String GREEN = "\u001B[32m";
    //public String GREEN = "\u001B[32m";
     public String YELLOW = "\u001B[33m";
     public String BLUE = "\u001B[34m";
     public String RESET = "\u001B[0m";
	 public void printLine(int length,String str) {
		for(int l=0;l<=length;l++) {
			System.out.print(str);
		}
		System.out.println("");
	}
	public int checkPin() throws InvalidPinException {
		Scanner sc = new Scanner(System.in);
		do {
			System.out.print(GREEN +"Enter Your PIN:-"+RESET);
			String userPin = sc.next();
			if(pin.equals(userPin)) {
				this.verfied=true;
				System.out.println("Success");
				return 1;
			}else {
				this.totalAttempt--;
				if(totalAttempt>0)
				System.out.println(RED +"Invalid Pin" +RESET);
			}
			if(this.totalAttempt==0) {
				throw new InvalidPinException(RED +"Invalid Pin Maximum Limit Reached Wait for 15 minutes"+RESET);
			}
		}while(this.totalAttempt>0);
		return 0;
		
	}
	public void showBalance() {
		System.out.println(BLUE + "Your Balance Amount is: "+Balance + RESET);
	}
	public void showScreen() {
		this.printLine(42, "=");
		System.out.println(YELLOW+"  Welcome To Jk Banking Solution" +RESET);
		this.printLine(42, "=");
		this.printLine(42, "*");
		this.printLine(0, BLUE+"    1. Check Balance");
		this.printLine(0, "    2. Withdraw Amount");
		this.printLine(0, "    3. Exit"+RESET);
		this.printLine(42, RESET +"*");
	}
	
	public void withdrawAmount()throws BalanceException {
		System.out.print(GREEN + "Enter amount to withdraw: - "+RESET);
		int sum  = sc.nextInt();
		if(sum>Balance) {
			throw new BalanceException(RED + " You have only "+Balance+" Left in your account"+RESET);
		}
		Balance = Balance - sum;
		System.out.println(YELLOW+" Your Amount is withdrawn successfully,Remaining Balance is "+Balance+" ,collect your cash "+RESET);
		
	}
}
