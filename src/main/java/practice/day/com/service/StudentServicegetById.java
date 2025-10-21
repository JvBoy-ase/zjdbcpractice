package practice.day.com.service;

import practice.day.com.model.Student;
import practice.day.com.dao.*;
import practice.day.com.daoimpl.*;
public class StudentServicegetById {
	public static void getIdStudent(int studentId) {
		
		StudentsDAO dao = new StudentsDAOImpl();
		
	    Student student = dao.getById(studentId);
	    if (student != null) {
	        System.out.println(student); // calls toString()
	    } else {
	        System.out.println("Student not found.");
	    }
	}
}
