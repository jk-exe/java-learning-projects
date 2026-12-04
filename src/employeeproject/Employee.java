package employeeproject;

public class Employee {
	private int empId;
	private String empName;
	private String mobileNo;
	private String salary;
	
	Employee(int empId,String empName, String mobileNo, String salary){
		this.empId=empId;
		this.empName=empName;
		this.mobileNo=mobileNo;
		this.salary=salary;
	}
	public int getEmpId() {
	    return empId;
	}

	public String getEmpName() {
	    return empName.toUpperCase();
	}

	public String getMobileNo() {
	    return mobileNo;
	}
	public String getSalary() {
		return salary;
	}
	

}
