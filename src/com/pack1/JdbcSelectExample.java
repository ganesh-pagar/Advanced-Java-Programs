
package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JdbcSelectExample 
{
    public static void main(String[] args)
    {

        try 
        {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@//localhost:1521/ORCL",
                    "C##GANESH",      
                    "MANAGER"    
            );

            System.out.println("Connected to DB ✅");

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM emp");

            while (rs.next()) {
                int id = rs.getInt(1);
                String name = rs.getString(2);
                double salary = rs.getDouble(3);

                System.out.println(id + "  " + name + "  " + salary);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}