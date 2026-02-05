package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class UpdateTableMultipleRecords {

    static final String jdbcurl = "jdbc:mysql://localhost:3306/jfs46";
    static final String username = "root";
    static final String password = "root@123";

    public static void main(String[] args)
    {

        try (
            Connection con = DriverManager.getConnection(jdbcurl, username, password);
            Statement st = con.createStatement();)
        {
        	Scanner sc = new Scanner(System.in);
            System.out.print("Number of records to update: ");
            int noOfRecords = sc.nextInt();

            for (int i = 0; i < noOfRecords; i++)
            {

                System.out.print("Enter employee number: ");
                int eno = sc.nextInt();

                System.out.print("Enter new salary: ");
                double salary = sc.nextDouble();

                System.out.print("Enter new address: ");
                String address = sc.next();

                String sqlQuery =
                        "UPDATE employee SET esal = " + salary +
                        ", eaddr = '" + address + "'" +
                        " WHERE eno = " + eno;

                int rowsAffected = st.executeUpdate(sqlQuery);

                if (rowsAffected == 1)
                {
                    System.out.println("Record updated successfully");
                } else 
                {
                    System.out.println("Record not found");
                }
            }
        sc.close();
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
