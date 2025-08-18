
package jdbc_1;
// 1 import java sql package - completed
import java.sql.*;
public class JDBCProgram_2 {

	public static void main(String[] args) {
		// url,username and password for connecting with db
		String url="jdbc:mysql://localhost:3306/myjdbcdb1";
		String username="root";
		String password="samim@25037samim@250370000";
		// query to execute
		String query="create table Student(roll int,name varchar(10))";
		try {
			// 2.load the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded successfull");
			
			// 3 . Connection is established
			Connection con=DriverManager.getConnection(url,username,password);
			System.out.println("Connection is established");
			
			// Creating the statement
			Statement stmt=con.createStatement();
			
			// Executing the query
			stmt.execute(query);
			System.out.println("Query is executed");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
