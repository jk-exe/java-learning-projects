package employeeproject;

public class Student {
	private int studentId;
	private String studentName;
	private String className;
	private int rollNo;
	
	Student(int studentId, String studentName,String className,int rollNo){
		this.studentId = studentId;
		this.studentName=studentName;
		this.className=className;
		this.rollNo=rollNo;
	}
	public int getStudentId() {
		return this.studentId;
	}
	public String getStudentName(){
		return this.studentName;
	}
	public String getClassName() {
		return this.className;
	}
	public int getRollNo() {
		return this.rollNo;
	}
	 // Setters
    public void setStudentName(String name) {
        this.studentName = name;
    }

    public void setClassName(String cls) {
        this.className = cls;
    }

    public void setRollNo(int roll) {
        this.rollNo = roll;
    }

}
