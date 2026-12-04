package myproject;

public class SBI extends Bank {
	 @Override
	    double getRateOfInterest() {
	        return 7.5;
	    }
	@Override
	String getTotalMoney() {
		return "1 million inr";
	}

}
