package Controller;

import Model.Users;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.ArrayList;

public class UsersController {
    
    public static void createUsersTable(){
        String sql = "CREATE TABLE IF NOT EXISTS Users (\n"
                + "  userName TEXT PRIMARY KEY NOT NULL,\n"
                + "  password TEXT NOT NULL,\n"
                + "  name TEXT NOT NULL,\n"
                + "  surname TEXT NOT NULL,\n"
                + "  dateOfBirth TEXT NOT NULL,\n"
                + "  tc TEXT NOT NULL,\n"
                + "  email TEXT NOT NULL \n"
                + ");";
        
        try(Connection conn = DBConnect.connect(); Statement stmt = conn.createStatement();) {
            stmt.execute(sql);
            System.out.println("Users table created succesfully.");
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
     }
    
    
    public static void addUser(String userName, String password, String name, String surname, String dateOfBirth, String tc, String email) {
        String sql = "INSERT INTO Users ( userName, password, name, surname, dateOfBirth, tc, email) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?);";

        try (Connection conn = DBConnect.connect(); java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
            pstmt.setString(1, userName);
            pstmt.setString(2, password);
            pstmt.setString(3, name);
            pstmt.setString(4, surname);
            pstmt.setString(5, dateOfBirth);
            pstmt.setString(6, tc);
            pstmt.setString(7, email);
            
            // Sorguyu çalıştır
            pstmt.execute();
            System.out.println("User added successfully.");
            
        } catch (SQLException e) {
            System.out.println("Error inserting user: " + e.getMessage());
        }
    }
    
    
    public static ArrayList<Users> getAllUsers() {
        String sql = "SELECT * FROM Users";
        ArrayList<Users> usersList = new ArrayList<>();
    
        try (Connection conn = DBConnect.connect(); Statement stmt = conn.createStatement()) {
    
            ResultSet rs = stmt.executeQuery(sql);
    
            while (rs.next()) {
                String userName = rs.getString("userName");  
                String password = rs.getString("password"); 
                String name = rs.getString("name"); 
                String surname = rs.getString("surname");
                String dateOfBirth = rs.getString("dateOfBirth");
                String tc = rs.getString("tc");
                String email = rs.getString("email");
    
                Users user = new Users(userName, password, name, surname, dateOfBirth, tc, email);
                usersList.add(user);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching users: " + e.getMessage());
        }
    
        return usersList;
    }
    
    public static Users getUserByUserName(String userName) {
        String sql = "SELECT * FROM Users WHERE userName = ?";
        Users user = null;
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, userName); 
    
            ResultSet rs = pstmt.executeQuery();
    
            if (rs.next()) {
                String username = rs.getString("userName");
                String password = rs.getString("password");
                String name = rs.getString("name");
                String surname = rs.getString("surname");
                String dateOfBirth = rs.getString("dateOfBirth");
                String tc = rs.getString("tc");
                String email = rs.getString("email");
                
                user = new Users(username, password, name, surname, dateOfBirth, tc, email);
                
            } else {
                System.out.println("No user found with username: " + userName);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching user: " + e.getMessage());
        }
        
        return user;
    }
    
    
    public static void updateUserName(String oldUserName, String newUserName) {
        String sql = "UPDATE Users SET userName = ? WHERE userName = ?";
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, newUserName);
            pstmt.setString(2, oldUserName);
            
            int rowsAffected = pstmt.executeUpdate();
        
            if (rowsAffected > 0) {
                System.out.println("Kullanıcı adı başarıyla güncellendi.");
            } else {
                System.out.println("Böyle bir kullanıcı bulunamadı.");
            }
            
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
    
    
    public static void updateEmail(String userName, String newEmail) {
        String sql = "UPDATE Users SET email = ? WHERE userName = ?";
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, newEmail);
            pstmt.setString(2, userName);
            
            int rowsAffected = pstmt.executeUpdate();
        
            if (rowsAffected > 0) {
                System.out.println("Email başarıyla güncellendi.");
            } else {
                System.out.println("Böyle bir kullanıcı bulunamadı.");
            }
            
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
    
    
    public static void changePassword(String userName, String newPassword) {
        String sql = "UPDATE Users SET password = ? WHERE userName = ?";
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, newPassword);
            pstmt.setString(2, userName);
            
            int rowsAffected = pstmt.executeUpdate();
        
            if (rowsAffected > 0) {
                System.out.println("Şifre başarıyla güncellendi.");
            } else {
                System.out.println("Böyle bir kullanıcı bulunamadı.");
            }
            
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
    
    
    public static void removeAccount(String userName) {
        String sql = "DELETE FROM Users WHERE userName = ?";
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, userName);
            
            int rowsAffected = pstmt.executeUpdate();
        
            if (rowsAffected > 0) {
                System.out.println("Hesap başarıyla silindi: " + userName);
            } else {
                System.out.println("Böyle bir kullanıcı bulunamadı.");
            }
            
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
    
    
    
    
    
    
    
}
