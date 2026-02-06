package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class FetchData
{
	static final String jdbcurl = "jdbc:mysql://localhost:3306/jfs46";
	static final String username = "root";
	static final String password = "root@123";
		public static void main(String[] args) 
		{
			String selectQuery= "Select*from employee";
			try(Connection con=	DriverManager.getConnection(jdbcurl,username,password);
					Statement statement = con.createStatement();
					ResultSet resultSet = statement.executeQuery(selectQuery)){
				System.out.println("ENO\tENAME\tESAL\tEADDR");
				System.out.println("===========================================");
			 while(resultSet.next()) {
				 int eno=resultSet.getInt(1);
				 String ename=resultSet.getString(2);
				 double esal= resultSet.getDouble(3);
				 String eaddr=resultSet.getString(4);
				 System.out.println(eno+"\t"+ename+"\t"+esal+"\t"+eaddr);
			 }
	
			}
			catch(SQLException e) {
				e.printStackTrace();
		}
   }
}