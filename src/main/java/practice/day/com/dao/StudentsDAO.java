package practice.day.com.dao;

import java.util.List;

import practice.day.com.model.Student;

public interface StudentsDAO {
	public void addStudent(Student student);
	public List<Student> getAllUsers();
	public void deleteStudent(int i);
	public Student getById(int i);
	}
