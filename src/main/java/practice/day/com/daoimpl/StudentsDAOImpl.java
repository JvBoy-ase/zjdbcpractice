package practice.day.com.daoimpl;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;



import practice.day.com.dao.StudentsDAO;
import practice.day.com.db.DataSource;
import practice.day.com.model.Student;

public class StudentsDAOImpl implements StudentsDAO {

	

	@Override
	public void addStudent(Student student) {
		// TODO Auto-generated method stub
		try (Connection connect = DataSource.getConnection()){
			String sql = "INSERT INTO students  ( name, email , age) VALUES(?,?,?)";
			PreparedStatement stmt = connect.prepareStatement(sql);
			stmt.setString(1, student.getName());
			stmt.setString(2, student.getEmail());
			stmt.setInt(3, student.getAge());
			stmt.executeUpdate();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Student> getAllUsers() {
		// TODO Auto-generated method stub
		List<Student> students  = new ArrayList<>();
		String sql = "SELECT * FROM students";
		try (Connection connection =DataSource.getConnection()){
			PreparedStatement stmt =connection.prepareStatement(sql);
			ResultSet rs = stmt.executeQuery();
			
			while(rs.next()) {
			Student st = new Student();
			st.setId(rs.getInt("id"));
			st.setName(rs.getString("name"));
			st.setEmail(rs.getString("email"));
			st.setAge(rs.getInt("age"));
			
			students.add(st);
			
				
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		return students;
	}

	@Override
	public void deleteStudent(int i) {
		// TODO Auto-generated method stub
		try (Connection connection = DataSource.getConnection()){
			String sql = "DELETE FROM students WHERE id = ?";
			PreparedStatement stsmt = connection.prepareStatement(sql);
			stsmt.setInt(1, i);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public Student getById(int i) {
		try (Connection connect = DataSource.getConnection()){
			String sql = "SELECT * FROM students WHERE id = ?";
			PreparedStatement stmt = connect.prepareStatement(sql);
			stmt.setInt(1, i);
			ResultSet rs = stmt.executeQuery();
			
			
			 
			 
			 if(rs.next()) {
				 
			int	 id = rs.getInt("id");
			String name =(rs.getString("name"));
			String email =(rs.getString("email"));
			int age = (rs.getInt("age"));
				 
			return new Student(id,name, email, age);
			 }
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
		
		
		
		
		
	}


	
	
	
}
