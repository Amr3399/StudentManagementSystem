
import java.sql.SQLException;
import java.util.Scanner;
import java.util.List; 

public class Main {

    public static void main(String[] args) {
    	Scanner input= new Scanner(System.in);

        try  (StudentDAO dao = new StudentDAO()){
        	int choice;
        
        do {
        	System.out.println("=== Student Managment System===");
        	System.out.println("1. Add Student");
        	System.out.println("2. View Student" );
        	System.out.println("3. Update Student ");
        	System.out.println("4 Delete Student ");
        	System.out.println("0. Exit");
        	
        	
        	
        	System.out.println("Choose an option");
        	
        	
        	
         choice = input.nextInt();
        	
        	switch (choice) {
        		
        	case 1:
        		input.nextLine();
        		System.out.println("Enter student name:  ");
        		String name=input.nextLine();
        		System.out.println("Enter student age");
        		int age = input.nextInt();
        		Student student = new Student(name,age);
        		
        		dao.addStudent(student);
        		break;
        	
        	case 2:
        		List<Student> students = dao.getAllStudents();
        		for (Student currentstudent:students) {
        		System.out.println( 
        				currentstudent.getId()+" | "+
        				currentstudent.getName()+" | " +
        				currentstudent.getAge()
        				
        				
        				);
        		
        		}
        		break;
        		
        	case 3:
        		System.out.println("Enter student ID");
        		int id = input.nextInt();
        		System.out.println("Enter new age");
        		int newAge= input.nextInt();
        		
        		dao.updateStudent(id,newAge);
        		break;
        		
        	case 4:
        		System.out.println("Enter student Id to delete ");
        		int deleteId = input.nextInt();
        		dao.deleteStudent(deleteId);
        		break;
        	
        	
        	
        	case 0:
        		System.out.println("Goodbuy ");
        		break;
        	default:
        		System.out.println("Invalid option ");
        		
        	
        	
        	
        	}

            
        }
        	      	while (choice!=0);
        

         } catch (SQLException e) {

            System.out.println(e.getMessage());

        }
        input.close();
    }
}
