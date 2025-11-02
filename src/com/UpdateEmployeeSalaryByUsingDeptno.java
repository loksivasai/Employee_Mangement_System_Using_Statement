package com;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateEmployeeSalaryByUsingDeptno 
{
	public static void main(String[] args) 
	{
		//UpdateEmployeeSalaryByUsingDeptno 
		String update = "update employee_details  set Emp_Salary = 200000 where Emp_Deptno=10";
		
        try 
        {
        	//1.LOAD THE DRIVER CLASS
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//2.ESTABLISH THE CONNECTION
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/a14_advance_java?user=root&password=root");
			
			//3.CREATE A PLATFORM
			Statement statement = connection.createStatement();
			
			//4.EXECUTE QUERY
		     int result = statement.executeUpdate(update);
		     
		     if(result > 0)
		     {
		    	System.out.println("Employee salary Updated Successfully...");
		     }
		     else
		     {
		    	System.out.println("NO Employee Salary Updated..");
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
