package Controller;

import Model.RentedBooks;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.ArrayList;

public class RentedBooksController {
    
    public static void createRentedBooksTable(){
        String sql = "CREATE TABLE IF NOT EXISTS RentedBooks (\n"
                + "  memberID INTEGER NOT NULL,\n"
                + "  bookID INTEGER NOT NULL,\n"
                + "  rentDate TEXT NOT NULL,\n"
                + "  dueDate TEXT NOT NULL\n"
                + ");";
        
        try(Connection conn = DBConnect.connect(); Statement stmt = conn.createStatement();) {
            stmt.execute(sql);
            System.out.println("RentedBooks table created succesfully.");
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    
    
    public static void addRentedBook(int mid, int bid, String rentD, String dueD) {
        String sql = "INSERT INTO RentedBooks (memberID, bookID, rentDate, dueDate) "
                    + "VALUES (?, ?, ?, ?);";

        try (Connection conn = DBConnect.connect(); java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
            pstmt.setInt(1, mid);
            pstmt.setInt(2, bid);
            pstmt.setString(3, rentD);
            pstmt.setString(4, dueD);
            
            pstmt.executeUpdate();
            System.out.println("RentedBook added successfully.");
            
        } catch (SQLException e) {
            System.out.println("Error inserting user: " + e.getMessage());
        }
    }
    
    
    public static void deleteRentedBookById(int mid, int bid) {
        String sql = "DELETE FROM RentedBooks WHERE memberID = ? AND bookID = ?";
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, mid);
            pstmt.setInt(2, bid);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("RentedBook başarıyla iade edildi.");
            } else {
                System.out.println("Belirtilen ID'ye sahip bir üye bulunamadı.");
            }
            
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
    
    
    public static ArrayList<RentedBooks> getAllRBooksByMid(int mid) {
        String sql = "SELECT * FROM RentedBooks WHERE memberID = ?";
        ArrayList<RentedBooks> rentedBooksList = new ArrayList<>();
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, mid);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int bid = rs.getInt("bookID");
                    String rentDate = rs.getString("rentDate");
                    String dueDate = rs.getString("dueDate");
                    
                    RentedBooks rentedBook = new RentedBooks(mid, bid, rentDate, dueDate);
                    rentedBooksList.add(rentedBook);
                }
            }
        } catch (SQLException e) {
            System.err.println("Veritabanı hatası: " + e.getMessage());
        }
        return rentedBooksList;
    }
    
    
    public static ArrayList<RentedBooks> getAllRBooksByBid(int bid) {
        String sql = "SELECT * FROM RentedBooks WHERE bookID = ?";
        ArrayList<RentedBooks> rentedBooksList = new ArrayList<>();
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, bid);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int mid = rs.getInt("memberID");
                    String rentDate = rs.getString("rentDate");
                    String dueDate = rs.getString("dueDate");
                    
                    RentedBooks rentedBook = new RentedBooks(mid, bid, rentDate, dueDate);
                    rentedBooksList.add(rentedBook);
                }
            }
        } catch (SQLException e) {
            System.err.println("Veritabanı hatası: " + e.getMessage());
        }
        return rentedBooksList;
    }
    
    
    public static RentedBooks getRBooksByBid(int mid, int bid) {
        String sql = "SELECT * FROM RentedBooks WHERE memberID = ? AND bookID = ?";
        RentedBooks rentedBook = null;
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, mid);
            pstmt.setInt(2, bid);
            
            ResultSet rs = pstmt.executeQuery();
    
            if (rs.next()) {
                String rentD = rs.getString("rentDate");
                String dueD = rs.getString("dueDate");
                
                rentedBook = new RentedBooks(mid, bid, rentD, dueD);
                
            } else {
                System.out.println("No book found with id: " + mid);
            }
        } catch (SQLException e) {
            System.err.println("Veritabanı hatası: " + e.getMessage());
        }
        return rentedBook;
    }
    
    
    
}
