package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteEmployeeDetailsByEmailID 
{
	public static void main(String[] args) 
	{
		//Delete employee details by using email id..
		String delete = "delete from employee_details where Emp_Email_id = 'loksivasai@gmail.com' ";
		
        try 
        {
        	//1.LOAD THE DRIVER CLASS
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//2.ESTABLISH THE CONNECTION
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/a14_advance_java?user=root&password=root");
			
			//3.CREATE A PLATFORM
			Statement statement = connection.createStatement();
			
			//4.EXECUTE QUERY
		     int result = statement.executeUpdate(delete);
		     
		     if(result != 0)
		     {
		    	System.out.println("Employee Details Deleted Successfully...");
		     }
		     else
		     {
		    	System.out.println("NO Employee Found...");
		     }
		     
		     //6.CLOSE THE CONNECTION
		     connection.close();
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
