package practice.day.com.service;



import practice.day.com.daoimpl.StudentsDAOImpl;
import practice.day.com.model.Student;

public class StudentService {
	
	
	public static void servAdd(String name, String email, int age) {

	Student student = new Student( name, email, age);
	
	StudentsDAOImpl impl = new StudentsDAOImpl();
	
	impl.addStudent(student);
	}
}
