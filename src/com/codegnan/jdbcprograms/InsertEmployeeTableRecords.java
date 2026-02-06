package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class InsertEmployeeTableRecords 
{
	
	static final String jdbcurl = "jdbc:mysql://localhost:3306/jfs46";
    static final String username = "root";
    static final String password= "root@123";
	    public static void main(String[] args) 
	    {
	    	try(Connection con=
	    			DriverManager.getConnection(jdbcurl,username,password);
	    			Statement st=con.createStatement())
	    	{
	    		String sqlQuery = "insert into employee(eno,ename,esal,eaddr)"
	    				+"values(111,'sathwika',60000,'mlg')";
	    		int rowsAffected=st.executeUpdate(sqlQuery);
	    		if(rowsAffected==1)
	    		{
	    			System.out.println("record inserted succcessfully");
	    		}
	    		else
	    		{
	    			System.out.println("record insertion failed");
	    		}
	    	}
	    	catch(SQLException e)
	    	{
	    		e.printStackTrace();
	    	}
	    }
}
