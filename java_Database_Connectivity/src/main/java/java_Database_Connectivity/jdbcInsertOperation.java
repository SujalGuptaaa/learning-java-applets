package java_Database_Connectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class jdbcInsertOperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/studentdb";
		String user = "root";
		String pasword = "root";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Registred...");
			Connection connection = DriverManager.getConnection(url, user, pasword);
			System.out.println("connection establised successfully...");
			String query = "insert into tbl_student values (?,?,?)";
			PreparedStatement psmt = connection.prepareStatement(query);
			psmt.setInt(1,100);
			psmt.setString(2,"sujal");
			psmt.setString(3, "CSE");
			int i = psmt.executeUpdate();
			if(i>0) 
			{
				System.out.println("Record insert successfully..");
			}
			else
			{
				System.out.println("Record not insert successfully..");
			}
		} catch (Exception e) {
			System.out.println("Exception Handled: "+e);
		}

	}

}
