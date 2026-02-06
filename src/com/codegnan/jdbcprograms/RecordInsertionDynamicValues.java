package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class RecordInsertionDynamicValues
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
    		Scanner sc = new Scanner(System.in);
    		System.out.println("Number of records:");
    		int noOfRecords=sc.nextInt();
    		for(int i=0;i<noOfRecords;i++)
    		{
    		System.out.print("Enter employee number:");
    		int number = sc.nextInt();
    		System.out.print("Enter employee name:");
    		String name = sc.next();
    		System.out.print("Enter employee Salary:");
    		double salary = sc.nextDouble();
    		System.out.print("Enter employee Address:");
    		String address = sc.next();
    		String sqlQuery="insert into employee(eno,ename,esal,eaddr)"
    				+"values("+number+",'"+name+"',"+salary+",'"+address+"')";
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
    	sc.close();	
    	}
    	catch(SQLException e)
		{
			e.printStackTrace();
		}

	}

}
