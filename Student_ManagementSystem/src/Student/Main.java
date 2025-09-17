package Student;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
	public static void main(String args[]) {
		Scanner sc= new Scanner(System.in);
		
		ArrayList<Student> students = new ArrayList<>();
		
		students.add(new Student("Dharshan",1,90));
		students.add(new Student("Tharun",2,100));
		students.add(new Student("Tharunesh",3,50));
		
		
		while(true) {
			System.out.println("\n===== Student Management System =====\r\n"
					+ "1. View All Students\r\n"
					+ "2. Add Students\r\n"
					+ "3. Search Student\r\n"
					+ "4. Delete Student\r\n"
					+ "5. Exit\r\n"
					+ "Enter your choice:\r\n"
					+ "");
			int choice = sc.nextInt();
			
			if(choice==1) {
				if(students.isEmpty()) {
					System.out.println("No Students available");
				}
				else {
					for(Student s : students) {
						System.out.println("Name: "+s.getName()+" "+"Roll No: "+s.getRollno()+" "+"Marks: "+s.getMarks()+"\n");
					}
				}
			}
			else if(choice==2) {
				
				int rollno;
				while(true) {
				System.out.println("Enter roll no: ");
				rollno = sc.nextInt();
				sc.nextLine();
				
				boolean exist=false;
				for(Student s : students) {
				if(rollno==s.getRollno()) {
					System.out.println("Roll no already exist please add in different roll no!");
					exist=true;
					break;
				}
				
				}
				if(!exist) break;
				}
				
				System.out.println("Enter Name: ");
				String name = sc.nextLine();
				
				
				
				int marks;
				while (true) {
				    System.out.print("Enter Marks: ");
				    if (sc.hasNextInt()) {
				        marks = sc.nextInt();
				        sc.nextLine(); // consume newline
				        if (marks >= 0 && marks <= 100) break;
				        else System.out.println("Invalid Marks! Must be between 0 and 100.");
				    } else {
				        System.out.println("Invalid input! Please enter a number.");
				        sc.nextLine();
				    }
				}

				students.add(new Student(name, rollno, marks));
				System.out.println("Student added successfully!");
				
			}
			
			
			else if(choice==3) {
				boolean found=false;
				System.out.println("Enter the Student roll_no you want to search: ");
				int search = sc.nextInt();
				
				for(Student s:students) {
					if(s.getRollno()==search) {
						System.out.println("Name: "+s.getName()+" "+"Roll No: "+s.getRollno()+" "+"Marks: "+s.getMarks()+"\n");
						found=true;
						break;
					}
					
				}
				if(!found) {
					System.out.println("No such records available");
				}
			}
			
			else if(choice == 4) {
			    System.out.print("Enter Roll No to delete: ");
			    
			    int delno = sc.nextInt();
			    sc.nextLine(); // consume newline

			    boolean exist = false;

			    for (int i = 0; i < students.size(); i++) {
			        if (students.get(i).getRollno() == delno) {
			            students.remove(i);
			            System.out.println("Student with Roll No " + delno + " deleted successfully.");
			            exist = true;
			            break; // stop loop after deleting
			        }
			    }

			    if (!exist) {
			        System.out.println("Student with Roll No " + delno + " not found.");
			    }
			}
			else if(choice==5) {
				System.out.println("Exited Successfully!");
				break;
			}

}
}

}
