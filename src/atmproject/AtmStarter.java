package atmproject;
import java.util.Scanner;
public class AtmStarter {
	
	public static String YELLOW = "\u001B[33m";
    public static String BLUE = "\u001B[34m";
    public static String RESET = "\u001B[0m";
    public static String GREEN = "\u001B[32m";
	public static String RED = "\u001B[31m";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			AtmMachine atmObj = new AtmMachine();
			atmObj.showScreen();
			Scanner sc = new Scanner(System.in);
//			atmObj.printLine(42, "=");
//			System.out.println(YELLOW+"  Welcome To Jk Banking Solution" +RESET);
//			atmObj.printLine(42, "=");
//			atmObj.printLine(42, "*");
//			atmObj.printLine(0, BLUE+"    1. Check Balance");
//			atmObj.printLine(0, "    2. Withdraw Amount");
//			atmObj.printLine(0, "    3. Exit"+RESET);
//			atmObj.printLine(42, RESET +"*");
			System.out.println("Enter Your Choice ? ");
			int option = sc.nextInt();
			if(option>0) {
				int verify = atmObj.checkPin();
				if(verify==1) {
					do {
						switch(option) {
						case 1:
							atmObj.showBalance();
							break;
						case 2:
							atmObj.withdrawAmount();
							break;
						 case 3:
					          System.out.println(GREEN + "Thank you for banking with us!" + RESET);
					          break;
					        default:
					            System.out.println(RED + "Invalid choice!"+RESET);
						}
						 if(option != 3) {
						        System.out.println("Enter your next choice: ");
						        option = sc.nextInt();
						    }
					}while(option!=3);
					
				}
				
			}
		}catch(Exception e) {
			System.out.println(e.getMessage());
			
		}
	}

}
