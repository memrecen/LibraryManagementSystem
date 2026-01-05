package Controller;

import Model.Books;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.util.ArrayList;

public class BooksController {
    
    public static void createBooksTable(){
        String sql = "CREATE TABLE IF NOT EXISTS Books (\n"
                + "  id INTEGER PRIMARY KEY,\n"
                + "  title TEXT NOT NULL,\n"
                + "  author TEXT NOT NULL,\n"
                + "  releaseYear TEXT NOT NULL,\n"
                + "  genre TEXT NOT NULL,\n"
                + "  numberOfPage TEXT NOT NULL,\n"
                + "  stock INTEGER NOT NULL, \n"
                + "  preface TEXT DEFAULT 'No_preface' \n"
                + ");";
        
        try(Connection conn = DBConnect.connect(); Statement stmt = conn.createStatement();) {
            stmt.execute(sql);
            System.out.println("Books table created succesfully.");
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
     }
    
    
    public static void addBook(String title, String author, String releaseYear, String genre, String numberOfPage, int stock, String preface) {
        String sql = "INSERT INTO Books (title, author, releaseYear, genre, numberOfPage, stock, preface) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?);";

        try (Connection conn = DBConnect.connect(); java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setString(3, releaseYear);
            pstmt.setString(4, genre);
            pstmt.setString(5, numberOfPage);
            pstmt.setInt(6, stock);
            pstmt.setString(7, preface);
            
            pstmt.executeUpdate();
            System.out.println("Book added successfully.");
            
        } catch (SQLException e) {
            System.out.println("Error inserting user: " + e.getMessage());
        }
    }
    
    
    public static ArrayList<Books> getAllBooks() {
        String sql = "SELECT * FROM Books";
        ArrayList<Books> booksList = new ArrayList<>();
    
        try (Connection conn = DBConnect.connect(); Statement stmt = conn.createStatement()) {
    
            ResultSet rs = stmt.executeQuery(sql);
    
            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                String releaseYear = rs.getString("releaseYear");
                String genre = rs.getString("genre");
                String numberOfPage = rs.getString("numberOfPage");
                int stock = rs.getInt("stock");
                String preface = rs.getString("preface");
                
                Books book = new Books(id, title, author, releaseYear, genre, numberOfPage, stock, preface);
                booksList.add(book);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching users: " + e.getMessage());
        }
    
        return booksList;
    }
    
    public static Books getBookById(int id) {
        String sql = "SELECT * FROM Books WHERE id = ?";
        Books book = null;
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id); 
    
            ResultSet rs = pstmt.executeQuery();
    
            if (rs.next()) {
                int bid = rs.getInt("id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                String releaseYear = rs.getString("releaseYear");
                String genre = rs.getString("genre");
                String numberOfPage = rs.getString("numberOfPage");
                int stock = rs.getInt("stock");
                String preface = rs.getString("preface");
                
                book = new Books(bid, title, author, releaseYear, genre, numberOfPage, stock, preface);
                
            } else {
                System.out.println("No book found with id: " + id);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching user: " + e.getMessage());
        }
        return book;
    }
    
    
    public static void updateBookInfo(int bookId, String title, String author, String releaseYear, String genre, String numberOfPage, int stock, String preface) {
        String sql = "UPDATE Books SET title = ?, author = ?, releaseYear = ?, genre = ?, numberOfPage = ?, stock = ?, preface = ? WHERE id = ?";
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setString(3, releaseYear);
            pstmt.setString(4, genre);
            pstmt.setString(5, numberOfPage);
            pstmt.setInt(6, stock);
            pstmt.setString(7, preface);
            pstmt.setInt(8, bookId);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("Kitap bilgileri başarıyla güncellendi.");
            } else {
                System.out.println("Belirtilen ID'ye sahip bir kitap bulunamadı.");
            }
            
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    public static void deleteBookById(int bookId) {
        String sql = "DELETE FROM Books WHERE id = ?";
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, bookId);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("Kitap başarıyla silindi.");
            } else {
                System.out.println("Belirtilen ID'ye sahip bir kitap bulunamadı.");
            }
            
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    
    public static LocalDate calculateDueDate(LocalDate rentDate, int numberOfPage) {
        int extraDays = 10+(numberOfPage / 50);
        return rentDate.plusDays(extraDays);
    }
    
    public static int calculateGrace(int numberOfPage) {
        int extraDays = 10+(numberOfPage / 50);
        return extraDays;
    }
    
    
    public static void updateBookStock(int bookId, int newStock) {
        String sql = "UPDATE Books SET stock = ? WHERE id = ?";
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, newStock);
            pstmt.setInt(2, bookId);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("Kitap stoğu başarıyla güncellendi.");
            } else {
                System.out.println("Belirtilen kitap ID'sine sahip bir kitap bulunamadı.");
            }
            
        } catch (SQLException e) {
            System.err.println("Veritabanı hatası: " + e.getMessage());
        }
    }
    
    
    
    
    
    
    
    
    
    
    
    
}
