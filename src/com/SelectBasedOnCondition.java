package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectBasedOnCondition 
{
	public static void main(String[] args)
	{
	String select = "select * from employee_details where Emp_Deptno=110";
	
	try
	{
		//load the driver class
		Class.forName("com.mysql.cj.jdbc.Driver");
		       
	   //establish the connection
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/a14_advance_java?user=root&password=root");
		
		//create a platform
		Statement statement=connection.createStatement();
		
		//execute the query
		ResultSet resultset= statement.executeQuery(select);
		
		if(resultset.isBeforeFirst())
		{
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
		
		}
		else
		{
			System.err.println("NO DATA FOUND....");
		}
		
	} catch (ClassNotFoundException e) {
		
		e.printStackTrace();
	} catch (SQLException e) {
	
		e.printStackTrace();
	}
	
}
}
