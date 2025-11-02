package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectAllEmployeeUsingSalary
{
	public static void main(String[] args) 
	{
		String select ="select * from employee_details where Emp_Salary>15000";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/a14_advance_java?user=root&password=root");
			
			Statement statement = connection.createStatement();
			
			ResultSet resultset=statement.executeQuery(select);

			if(resultset.isBeforeFirst())
			{
			 while(resultset.next())
			 {

					System.out.println("Employee Name:"+resultset.getString("Emp_Name"));
					System.out.println("Employee Salary:"+resultset.getDouble("Emp_Salary"));
					System.out.println("--------------------------------------------------------");
			 }
				
			}
			else
			{
				System.err.println("NO DATA FOUND,,,");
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
