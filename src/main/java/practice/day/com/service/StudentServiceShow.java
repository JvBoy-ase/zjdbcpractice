package practice.day.com.service;

import java.util.List;

import practice.day.com.daoimpl.StudentsDAOImpl;
import practice.day.com.model.Student;
import practice.day.com.dao.StudentsDAO;

public class StudentServiceShow {
	
	
	
	public static void servShow() {
	StudentsDAO dao = new StudentsDAOImpl();
	List<Student> students = dao.getAllUsers();
	System.out.println(String.format("%-5s | %-10s | %-20s | %-5s", "Id", "Name", "Email", "Age"));
	System.out.println("----------------------------------------------------------");
	for(Student st:students) {
		System.out.println(st);
		
		
		
	}
	}
}	   
