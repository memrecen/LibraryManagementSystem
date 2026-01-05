package Controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
    
    public static Connection connect(){
        try{
            String url = "jdbc:sqlite:db";
            Connection conn = DriverManager.getConnection(url);
            System.out.println("Connecting to database at: " + new java.io.File("db").getAbsolutePath());
            System.out.println("Connection to SQLite has been established");
            return conn;
        }catch(SQLException e){
            System.out.println("Connection error: " + e.getMessage());
            return null;
        }
    }
    
}
