package jdbc_1;

import java.util.*;
import java.sql.*;

public class Practice {
	/// Inserting the data
	public static void insert(Connection con) throws Exception{
		String query = "insert into employee values(?,?,?)";
		// Create preparedStatement
		PreparedStatement pstmt =  con.prepareStatement(query);
		Scanner sc = new Scanner(System.in);
		
		for(int i=0;i<4;i++) {
			System.out.println("Enter the employee id:");
			int empId = sc.nextInt();
			System.out.println("Enter the  employee name:");
			String name = sc.next();
			System.out.println("Enter the  employee salary:");
			double salary = sc.nextDouble();
			
			pstmt.setInt(1,empId);
			pstmt.setString(2,name);
			pstmt.setDouble(3,salary);
			pstmt.executeUpdate();
		}
		System.out.println("Interting of the data is completed");
	}
	/// Updating the data
	public static void update(Connection con) throws Exception{
		String query = "update employee set empId=? where salary = ?";
		// Create preparedStatement
		PreparedStatement pstmt =  con.prepareStatement(query);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the employee salary for update:");
		double salary = sc.nextDouble();
		
		System.out.println("Enter the employee id which will be update:");
		int empId = sc.nextInt();
		
		pstmt.setInt(1,empId);
		pstmt.setDouble(2,salary);
		pstmt.executeUpdate();
		
		System.out.println("Updating of the data is completed");
	}
	/// Deleting the data
	public static void delete(Connection con) throws Exception{
		String inquery = "delete from employee where empId=?";
		// Create preparedStatement
		PreparedStatement pstmt =  con.prepareStatement(inquery);
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter the employee id for deletion:");
		int empId = sc.nextInt();
		
		
		pstmt.setInt(1,empId);
		pstmt.executeUpdate();
		
		System.out.println("Deleting of the data is completed");
	}
	/// Fetching the data
	public static void fetch(Connection con) throws Exception{
		String query = "select * from employee";
		// Create preparedStatement
		Statement stmt =  con.createStatement();
		
		ResultSet rs = stmt.executeQuery(query);
		while(rs.next()) {
			System.out.println(rs.getInt(1)+"-"+rs.getString(2)+"-"+rs.getDouble(3));
		}
		
		
		System.out.println("Interting of the data is ccompleted");
	}
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/practice";
		String username = "root";
		String password = "samim@25037samim@250370000";
		// taking the user input
		Scanner sc = new Scanner(System.in);
		try {
			// load the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Establishing the connection
			Connection con = DriverManager.getConnection(url,username,password);
			System.out.println("Connection is established");
			
			// Enter your choice
			System.out.println("Enter your choice for operation:");
			int choice = sc.nextInt();
			switch(choice) {
				case 1:
					insert(con);
					fetch(con);
					break;
				case 2:
					update(con);
					fetch(con);
					break;
				case 3:
					delete(con);
					fetch(con);
					break;
				case 4:
					fetch(con);
					
					break;
				default:
					System.out.println("Invalid choice!!!");
					break;
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
