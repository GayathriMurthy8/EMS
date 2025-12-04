package com.jspider.ems.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    private static final String url="jdbc:mysql://localhost:3306/ems";
    private static final String user="root";
    private static final String password="Root@123";
   public static Connection con=null;

    public static Connection getDbConnection(){
        try{
          con= DriverManager.getConnection(url,user,password);
        }
        catch (SQLException e){
            throw new RuntimeException(e);

        }
        return con;
    }
}
