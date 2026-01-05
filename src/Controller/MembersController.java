package Controller;

import Model.Members;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class MembersController {
    
    public static void createMembersTable(){
        String sql = "CREATE TABLE IF NOT EXISTS Members (\n"
                + "  id INTEGER PRIMARY KEY,\n"
                + "  name TEXT NOT NULL,\n"
                + "  surname TEXT NOT NULL,\n"
                + "  tc TEXT NOT NULL,\n"
                + "  dob TEXT NOT NULL,\n"
                + "  phoneNum TEXT NOT NULL,\n"
                + "  eduStatus TEXT NOT NULL,\n"
                + "  gender TEXT NOT NULL, \n"
                + "  fine INTEGER NOT NULL\n"
                + ");";
        
        try(Connection conn = DBConnect.connect(); Statement stmt = conn.createStatement();) {
            stmt.execute(sql);
            System.out.println("Members table created succesfully.");
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    
    
    public static void addMember(String name, String surname, String tc, String dob, String phoneNum, String eduStatus, String gender) {
        String sql = "INSERT INTO Members (name, surname, tc, dob, phoneNum, eduStatus, gender, fine) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?);";

        try (Connection conn = DBConnect.connect(); java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
            pstmt.setString(1, name);
            pstmt.setString(2, surname);
            pstmt.setString(3, tc);
            pstmt.setString(4, dob);
            pstmt.setString(5, phoneNum);
            pstmt.setString(6, eduStatus);
            pstmt.setString(7, gender);
            pstmt.setInt(8, 0);
            
            pstmt.executeUpdate();
            System.out.println("Member added successfully.");
            
        } catch (SQLException e) {
            System.out.println("Error inserting user: " + e.getMessage());
        }
    }
    
    
    public static ArrayList<Members> getAllMembers() {
        String sql = "SELECT * FROM Members";
        ArrayList<Members> membersList = new ArrayList<>();
    
        try (Connection conn = DBConnect.connect(); Statement stmt = conn.createStatement()) {
    
            ResultSet rs = stmt.executeQuery(sql);
    
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String surname = rs.getString("surname");
                String tc = rs.getString("tc");
                String dob = rs.getString("dob");
                String phoneNum = rs.getString("phoneNum");
                String eduStatus = rs.getString("eduStatus");
                String gender = rs.getString("gender");
                int fine = rs.getInt("fine");
                
                Members member = new Members(id, name, surname, tc, dob, phoneNum, eduStatus, gender, fine);
                membersList.add(member);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching users: " + e.getMessage());
        }
    
        return membersList;
    }
    
    
    public static Members getMemberById(int id) {
        String sql = "SELECT * FROM Members WHERE id = ?";
        Members member = null;
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id); 
    
            ResultSet rs = pstmt.executeQuery();
    
            if (rs.next()) {
                int mid = rs.getInt("id");
                String name = rs.getString("name");
                String surname = rs.getString("surname");
                String tc = rs.getString("tc");
                String dob = rs.getString("dob");
                String phoneNum = rs.getString("phoneNum");
                String eduStatus = rs.getString("eduStatus");
                String gender = rs.getString("gender");
                int fine = rs.getInt("fine");
                
                member = new Members(id, name, surname, tc, dob, phoneNum, eduStatus, gender, fine);
                
            } else {
                System.out.println("No member found with id: " + id);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching user: " + e.getMessage());
        }
        return member;
    }
    
    
    public static void updateMemberInfo(int id, String name, String surname, String tc, String dob, String phoneNum, String eduStatus, String gender) {
        String sql = "UPDATE Members SET name = ?, surname = ?, tc = ?, dob = ?, phoneNum = ?, eduStatus = ?, gender = ? WHERE id = ?";
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, name);
            pstmt.setString(2, surname);
            pstmt.setString(3, tc);
            pstmt.setString(4, dob);
            pstmt.setString(5, phoneNum);
            pstmt.setString(6, eduStatus);
            pstmt.setString(7, gender);
            pstmt.setInt(8, id);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("Üye bilgileri başarıyla güncellendi.");
            } else {
                System.out.println("Belirtilen ID'ye sahip bir üye bulunamadı.");
            }
            
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
    
    
    public static void deleteMemberById(int id) {
        String sql = "DELETE FROM Members WHERE id = ?";
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("Üye başarıyla silindi.");
            } else {
                System.out.println("Belirtilen ID'ye sahip bir üye bulunamadı.");
            }
            
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    public static int calculatePenalty(LocalDate dueDate, LocalDate returnDate) {
        int overdueDays = (int) ChronoUnit.DAYS.between(dueDate, returnDate);
        if (overdueDays > 0) {
            return 50+overdueDays*5;
        }
        return 0;
    }
    
    
    public static void updateMemberFine(int mid, int newFine) {
        String sql = "UPDATE Members SET fine = ? WHERE id = ?";
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, newFine);
            pstmt.setInt(2, mid);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("Ceza başarıyla güncellendi.");
            } else {
                System.out.println("Belirtilen üye ID'sine sahip bir üye bulunamadı.");
            }
        } catch (SQLException e) {
            System.err.println("Veritabanı hatası: " + e.getMessage());
        }
    }
    
    
}
