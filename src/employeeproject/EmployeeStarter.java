package employeeproject;
import java.util.Scanner;

public class EmployeeStarter {

	Scanner sc;
	EmployeeStarter(){
		sc=new Scanner(System.in);
	}
	public void registerEmployee() {
		EmployeeServices empService = new EmployeeServices();
		
			try {
				do {
					System.out.print("Enter Employee Id:- ");
					String choice = sc.nextLine();
		            if (choice.equals("!")) {
		            	empService.showEmployee();
		                break;
		            }
					int eid =Integer.parseInt(choice);
					System.out.print("Enter Employee Name:- ");
					String ename = sc.nextLine();
					System.out.print("Enter Employee Mobile No:- ");
					String mobNo= sc.nextLine();
					System.out.print("Enter Salary:- ");
					String salary= sc.nextLine();
					Employee empObj = new Employee(eid,ename,mobNo,salary);
					empService.addEmployee(empObj);
					System.out.println("Enter ! to reset");
					
				}while(true);
				}
			catch(Exception e) {
				System.out.println(e.getMessage());
				
			}
			
	}
	public void showScreen() {
		System.out.println("=================================================");
		System.out.println("    Welcome to Employee Management System   ");
		System.out.println("=================================================");
		System.out.println("*************************************************");
		System.out.println("       1. Add Employee");
		System.out.println("       2. View Employee");
		System.out.println("       3. Duplicate Salary");
		System.out.println("       4. EXist");
		System.out.println("*************************************************");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//EmployeeStarter obj = new EmployeeStarter();
		EmployeeServices empService = new EmployeeServices();
		
		try {
			EmployeeStarter starter = new EmployeeStarter();
			starter.showScreen();
			System.out.print("Enter Your Choice:- ");
			int choice = starter.sc.nextInt();
			starter.registerEmployee();
//			switch(choice) {
//			case 1:
				starter.registerEmployee();
				//break;
			//case 2:
				//empService.showEmployee();
				//break;
			//case 3:
				//System.out.println("Exist Successfully");
				//break;
//			default:
//				System.out.println("Invalid choice !");
//				break;
//			}
			
			//starter.registerEmployee();
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}

}
