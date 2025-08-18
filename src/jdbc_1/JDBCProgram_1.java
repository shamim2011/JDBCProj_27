package jdbc_1;
// importing the sql
import java.sql.*;

public class JDBCProgram_1 {

	public static void main(String[] args) {
		// url,username and password for connecting with db
		String url="jdbc:mysql://localhost:3306/myjdbcdb1";
		String username="root";
		String password="samim@25037samim@250370000";
	
		try {
			// 2.load the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded successfull");
			
			// 3 . Connection is established
			DriverManager.getConnection(url,username,password);
			System.out.println("Connection is established");
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
