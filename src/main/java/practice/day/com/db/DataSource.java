package practice.day.com.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataSource {

	
	public static Connection getConnection() throws SQLException{
		
		return 	DriverManager.getConnection("jdbc:postgresql://localhost:5432/my_first_db","postgres","#Pogi123");
		
	}
	
	
}
