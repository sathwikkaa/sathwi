package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateSingleRecord {

    static final String jdbcurl = "jdbc:mysql://localhost:3306/jfs46";
    static final String username = "root";
    static final String password = "root@123";

    public static void main(String[] args) {

        try (
            Connection con = DriverManager.getConnection(jdbcurl, username, password);
            Statement st = con.createStatement()
        ) {

            String sqlQuery =
                    "UPDATE employee " +
                    "SET ename = 'sathwika', esal = 65000, eaddr = 'mlg' " +
                    "WHERE eno = 111";

            int rowsAffected = st.executeUpdate(sqlQuery);

            if (rowsAffected == 1) {
                System.out.println("record updated successfully");
            } else {
                System.out.println("record update failed");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

