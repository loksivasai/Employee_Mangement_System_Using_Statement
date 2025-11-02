package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectAllEmployeeDeatilsUsingDeptnoOrID 
{
	public static void main(String[] args) 
	{
		String select ="select * from employee_details where Emp_Deptno=20||Emp_Id=3";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/a14_advance_java?user=root&password=root");
			
			Statement statement = connection.createStatement();
			
			ResultSet resultset
			=statement.executeQuery(select);

			if(resultset.isBeforeFirst())
			{
				while(resultset.next())
				{
				System.out.println("Employee Id:"+resultset.getString("Emp_Id"));
				System.out.println("Employee Name:"+resultset.getString("Emp_Name"));
				System.out.println("Employee Salary:"+resultset.getInt("Emp_Salary"));
				System.out.println("Employee dept num:"+ resultset.getInt("Emp_Deptno"));
				System.out.println("Employee Email id:"+resultset.getString("Emp_Email_id"));
				System.out.println("Employee Mobile Num:"+resultset.getBigDecimal("Emp_Mobile_Number"));
				System.out.println("--------------------------------------------------------");
				}
			}
			else
			{
				System.err.println("NO DATA FOUND,,,");
			}

		} 
		catch (ClassNotFoundException e) 
		{
			e.printStackTrace();
		} 
		catch (SQLException e)
		{
		
			e.printStackTrace();
		}
		
	}


}
