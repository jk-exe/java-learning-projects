package employeeproject;
import java.util.Scanner;
public class StudentStarter {
	
	Scanner sc;
	StudentService sts;
	StudentStarter(){
		this.sc  = new Scanner(System.in);
		this.sts=new StudentService();
	}
	public void registerStudent() {
		try {
			System.out.print("Enter Student Id:- ");
			int id = sc.nextInt();
			sc.nextLine();
			System.out.print("Enter Student Name:- ");
			String str = sc.nextLine();
			System.out.print("Enter Class Name:- ");
			String cls = sc.nextLine();
			System.out.print("Enter Roll No:- ");
			int rlno = sc.nextInt();
			sc.nextLine();
			Student stObj = new Student(id,str,cls,rlno);
			sts.addStudent(stObj, id);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		//sts.viewStudent();
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StudentStarter strObj = new StudentStarter();
		strObj.sts.showScreen();
		do {
			try {
				System.out.println("Enter Your Choice ?");
				int choice = strObj.sc.nextInt();
				strObj.sc.nextLine();
				switch(choice) {
				case 1:
					strObj.registerStudent();
					break;
				case 2:
					strObj.sts.viewStudent();
					break;
				case 3:
					strObj.sts.deletedStudent();//Delete Student
					break;
				case 4:
					strObj.sts.editStudent();//Edit Student
					break;
				case 5:
					strObj.sts.searchStudent();//search Student
					break;
				case 6:
					strObj.sts.sortByName();//search Student
					break;
				default:
					System.out.println("Invalid choice !");
					break;
				}
			}catch(Exception e) {
				System.out.println(e.getMessage());
				strObj.sc.nextLine(); 
			}
			//System.out.println("Enter ! to stop inserting $ to edit");
		}while(true);
		
		
	}

}
