package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DropTable 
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
    		String sqlQuery="drop table employee";
    		st.executeUpdate(sqlQuery);
    		System.out.println("table deleted succcessfully");
    	}
    	catch(SQLException e)
		{
			e.printStackTrace();
		}
    			
    }

}
