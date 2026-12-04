package employeeproject;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Iterator;
public class EmployeeServices {

	ArrayList <Employee> employees = new ArrayList<>();
	 public void addEmployee(Employee emp)throws DuplicateException {
		 Iterator<Employee> itr = employees.iterator();
		 while(itr.hasNext()) {
			 Employee existingEmp = itr.next();
			 if(existingEmp.getEmpId()==emp.getEmpId()) {
				 throw new DuplicateException("Employee ID already Exist !!");
			 }
			 if(existingEmp.getMobileNo()==emp.getMobileNo()) {
				 throw new DuplicateException("Mobile No already Exist !!");
			 }
		 }
	    employees.add(emp);
	    System.out.println("Employee added successfully!");
	  }
	 public void showEmployee()
	 {
		 
		  System.out.println("==========*==================*============");
	      System.out.println("          EMPLOYEE DIRECTORY");
	      System.out.println("==========*==================*============");
	      System.out.println("==========================================");
	        for (Employee emp : employees) {
	            System.out.println(
	                emp.getEmpId() + "\t" +
	                emp.getEmpName() + "\t" +
	                emp.getMobileNo()+ "\t" +
	                emp.getSalary()
	            );
	        }

	        System.out.println("========================================");
	 }
	 
	 public void showGreaterSalary(int amt) {
		 List<Employee> filteredEmp = employees.stream()
			        .filter(n -> Integer.parseInt(n.getSalary()) > 40000)
			        .collect(Collectors.toList());
			        for(Employee e:filteredEmp) {
			        	System.out.println(e.getEmpName());
			        }
	 }
}
