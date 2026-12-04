package myproject;

public class BankMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 SBI sbi = new SBI();
	        HDFC hdfc = new HDFC();
	 
	        sbi.displayBankName();
	        System.out.println("SBI Interest Rate: " + sbi.getRateOfInterest() + "%");
	 
	        System.out.println("HDFC Interest Rate: " + hdfc.getRateOfInterest() + "%");
	        System.out.println("HDFC Total Money: " + hdfc.getTotalMoney() + "%");
	}

}
