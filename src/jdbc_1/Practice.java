package jdbc_1;

import java.sql.*;

public class Practice {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/practice";
		String username = "root";
		String password = "samim@25037samim@250370000";
		// Write the sql query
		String query = "create table student(rollNo int,name varchar(30))";
		try {
			// Load the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded successfully");
			// Establishing the connection
			Connection con = DriverManager.getConnection(url,username,password);
			System.out.println("Established the connection successfully");
			// Create a statement
			Statement stmt = con.createStatement();
			System.out.println("statement creation successfully");
			// execute the query &&
			stmt.execute(query);
			System.out.println("Query is executed successfully");
			
			// Getting the data by using resultSet
//			ResultSet rs = stmt.executeQuery(query);
//			while(rs.next()) {
//				System.out.println(rs.getInt(0)+"-"+rs.getString(query));
//			}
			stmt.close();
			con.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
