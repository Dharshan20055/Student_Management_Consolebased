package Student;

public class Student {
	private String name;
	private int rollno;
	private int marks;
	
	public  Student(String name, int rollno,int marks) {
		this.name = name;
		this.rollno =rollno;
		this.marks = marks;
	}
	
	public String getName() {
		return name;
	}
	public int getRollno() {
		return rollno;
	}
	public int getMarks() {
		return marks;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	public void setMarks(int marks) {
		this.marks=marks;
	}
}
