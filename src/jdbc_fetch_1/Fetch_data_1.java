package jdbc_fetch_1;

import java.sql.*;

public class Fetch_data_1 {
	public static void main(String[] args) {
		// url,username and password for connecting with db
		String url="jdbc:mysql://localhost:3306/myjdbcdb1";
		String username="root";
		String password="samim@25037samim@250370000";
		// query to execute
		String query="select * from student";
		try {
			
			// 3 . Connection is established
			Connection con=DriverManager.getConnection(url,username,password);
			System.out.println("Connection is established");
			
			// Creating the statement
			Statement stmt=con.createStatement();
			
			// Executing the query and getting the ResultSet
			ResultSet rs=stmt.executeQuery(query);
			// Fetching the data using ResultSet
			while(rs.next()) {
				System.out.println(rs.getInt(1)+" "+rs.getString(2));
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
