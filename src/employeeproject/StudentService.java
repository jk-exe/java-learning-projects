package employeeproject;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
public class StudentService implements CrudOperationInterface<Student> {
	Scanner sc;
	StudentService(){
		this.sc = new Scanner(System.in);
	}
	Map<Integer,Student> students = new HashMap<>();
	public void add(Student obj,int stId)throws DuplicateException {
		this.addStudent(obj, stId);
	}
	public void update(int id,String newName) {
		  if (students.containsKey(id)) {
		        students.get(id).setStudentName(newName);
		    } else {
		        System.out.println("Student ID does not exist!");
		    }
		
	}
	public void delete(int stId) {
		if(students.containsKey(stId)) {
			students.remove(stId);
			System.out.println("Student deleted Successfully!");
			this.view(new ArrayList<>(students.values()));
		}
	}
	
	public void addStudent(Student st,int stId)throws DuplicateException {
		if(students.containsKey(stId)) {
			//System.out.println("Student ID already exist");
			throw new DuplicateException("Student Id already exist!");
		}
		//validate Duplicate Roll No//
		if(!students.isEmpty() && this.checkDuplicateRollNo(st.getRollNo(), st.getClassName())) {
			throw new DuplicateException("Student Roll No already exist!");
		}
		
		students.put(stId, st);
	}
	public void view(List<Student> list) {
		String format = "| %-8s | %-25s | %-15s | %-10s |%n";
		  System.out.println("--------------------------------------------------------------------");

		    System.out.printf(format,
		            "ID", "Student Name", "Class", "Roll No");

		    System.out.println("------------------------------------------------------------------");
		    if(!students.isEmpty()) {
		    	for(Student s:list) {
				    // Get Map key
				    // Get Student object
				   // Student s = entry.getValue();
				    // Access Student class methods
				    System.out.printf(format,
				    		s.getStudentId(),
				    		s.getStudentName(),
				    		s.getClassName(),
				    		s.getRollNo());
				}
		    }else {
		    	System.out.println("No Record Available !!");
		    }
		    
		System.out.println("---------------------------------------------------------------------");
		
		
	}
	public void viewStudent() {
	    List<Student> list = new ArrayList<>(students.values());
	    view(list);  // Calling Method 2
	}

	public void deletedStudent() {
		System.out.println("Enter student Id to delte");
		int stId = this.sc.nextInt();
		this.delete(stId);
	}
	public void editStudent() {
		System.out.println("Enter student Id to edit");
		int stId = this.sc.nextInt();
		this.sc.nextLine();
		System.out.println("Enter Student name to edit");
		String name  = this.sc.nextLine();
		this.update(stId, name);
	}
	public void showScreen() {
		System.out.println("====================================================");
		System.out.println("           Student Management System                ");
		System.out.println("====================================================");
		System.out.println("     1.Add Student");
		System.out.println("     2.View Student");
		System.out.println("     3.Delete Student");
		System.out.println("     4.Edit Student");
		System.out.println("     5.Search Student");
		System.out.println("     6.Sort Student");
		System.out.println("====================================================");
	}
	public boolean checkDuplicateRollNo(int rollNo,String className) {
	  if(!students.isEmpty()) {
			for(Student s:students.values()) {
				if(s.getRollNo()==rollNo && s.getClassName().equalsIgnoreCase(className)) {
					return true;
				}
			}
		}
	  return false;
  }
	public void searchStudent() {
	  List<Student>result = new ArrayList<>();
	  System.out.println("Enter anything to search!");
	  String srh = this.sc.nextLine().trim();
	  boolean isNumeric = srh.matches("\\d+");
	  int rollno = isNumeric ?  Integer.parseInt(srh):0;
	  //int stdId =rollno;
	  
	  for(Student s:students.values())
	  {
		  if(isNumeric && (rollno==s.getStudentId() || rollno==s.getRollNo()) || srh==s.getStudentName() || srh==s.getClassName()) {
			  System.out.println(s.getRollNo());
			  result.add(s);
		  }
	  }
	  if(!result.isEmpty()) {
		  String format = "| %-8s | %-25s | %-15s | %-10s |%n";
		  System.out.println("--------------------------------------------------------------------");
		  System.out.printf(format,"ID", "Student Name", "Class", "Roll No");
		  System.out.println("------------------------------------------------------------------");
		  for(Student s:result) {
			  System.out.printf(format,
			    		s.getStudentId(),
			    		s.getStudentName(),
			    		s.getClassName(),
			    		s.getRollNo());
		  }
	  }else {
		  System.out.println("No Record Found !!");
	  }
  }
	public void sortById() {
	  Comparator<Student> comp = new Comparator<Student>() {
		    @Override
		    public int compare(Student s1, Student s2) {
		        return Integer.compare(
		            s1.getStudentId(),
		            s2.getStudentId()
		        );
		    }
		};
		List<Student> list = new ArrayList<>(students.values());
		list.sort(comp);
		for(Student s:list) {
			System.out.println(s.getStudentName());
		}
  }
	public void sortByName() {
	  Comparator<Student> comp = new Comparator<Student>() {
		    @Override
		    public int compare(Student s1, Student s2) {
		      return s1.getStudentName().compareTo(s2.getStudentName());
		    }
		};
		List<Student> list = new ArrayList<>(students.values());
		list.sort(comp);
		this.view(list);
//		for(Student s:list) {
//			System.out.println(s.getStudentName());
//		}
  }

}
