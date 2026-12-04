package myproject;

public class HDFC extends Bank {
	@Override
    double getRateOfInterest() {
        return 8.0;
    }
	@Override
	String getTotalMoney() {
		return "11 million inr";
	}

}
