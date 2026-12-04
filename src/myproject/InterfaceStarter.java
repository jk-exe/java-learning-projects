package myproject;

public class InterfaceStarter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Developer D = new Developer("jaikishan",15000,"Developer");
		D.work();
		D.showDetails();
		D.meeting();
		Manager M = new Manager("Rajeev Roushan",32000,"Manager");
		M.showDetails();
		M.work();
		M.meeting();
	}

}
