package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectAllEmployeeDetails 
{
	public static void main(String[] args)
	{
		String select = "select * from employee_details";
		
		try {
			//load the driver class
			Class.forName("com.mysql.cj.jdbc.Driver");
			       
		   //establish the connection
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/a14_advance_java?user=root&password=root");
			
			//create a platform
			Statement statement=connection.createStatement();
			
			//execute the query
			ResultSet resultset= statement.executeQuery(select);
			
			
			while (resultset.next()) 
			{
				System.out.println("Employee Id:"+resultset.getString("Emp_Id"));
				System.out.println("Employee Name:"+resultset.getString("Emp_Name"));
				System.out.println("Employee Salary:"+resultset.getDouble("Emp_Salary"));
				System.out.println("Employee dept num:"+ resultset.getInt("Emp_Deptno"));
				System.out.println("Employee Email id:"+resultset.getString("Emp_Email_id"));
				System.out.println("Employee Mobile Num:"+resultset.getBigDecimal("Emp_Mobile_Number"));
				System.out.println("--------------------------------------------------------");
			
			}
			
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
