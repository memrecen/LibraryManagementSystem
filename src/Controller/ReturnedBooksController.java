package Controller;

import Model.Books;
import Model.Members;
import Model.ReturnedBooks;
import Model.Users;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
/*
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
*/
import javax.swing.*;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;


public class ReturnedBooksController {
    
    public static void createReturnedBooksTable(){
        String sql = "CREATE TABLE IF NOT EXISTS ReturnedBooks (\n"
                + "  memberID INTEGER NOT NULL,\n"
                + "  bookID INTEGER NOT NULL,\n"
                + "  rentDate TEXT NOT NULL,\n"
                + "  returnDate TEXT,\n"
                + "  dueDate TEXT NOT NULL\n"
                + ");";
        
        try(Connection conn = DBConnect.connect(); Statement stmt = conn.createStatement();) {
            stmt.execute(sql);
            System.out.println("ReturnedBooks table created succesfully.");
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    
    
    public static void addReturnedBook(int mid, int bid, String rentD, String dueD) {
        String sql = "INSERT INTO ReturnedBooks (memberID, bookID, rentDate, dueDate) "
                    + "VALUES (?, ?, ?, ?);";

        try (Connection conn = DBConnect.connect(); java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
            pstmt.setInt(1, mid);
            pstmt.setInt(2, bid);
            pstmt.setString(3, rentD);
            pstmt.setString(4, dueD);
            
            pstmt.executeUpdate();
            System.out.println("ReturnedBook added successfully.");
            
        } catch (SQLException e) {
            System.out.println("Error inserting user: " + e.getMessage());
        }
    }
    
    
    public static void addReturnDate(int mid, int bid, String returnD) {
        String sql = "UPDATE ReturnedBooks SET returnDate = ? WHERE memberID = ? AND bookID = ? AND returnDate IS NULL";
        
        try (Connection conn = DBConnect.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, returnD);
            pstmt.setInt(2, mid);
            pstmt.setInt(3, bid);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("Return date added succesfully");
            } else {
                System.out.println("Belirtilen üye ID'sine veya kitap ID'sine sahip kayıt bulunamadı ya da returnDate zaten dolu.");
            }
        } catch (SQLException e) {
            System.err.println("Veritabanı hatası: " + e.getMessage());
        }
        
    }
    
    
    public static ArrayList<ReturnedBooks> getAllBooks() {
        String sql = "SELECT * FROM ReturnedBooks";
        ArrayList<ReturnedBooks> booksList = new ArrayList<>();
    
        try (Connection conn = DBConnect.connect(); Statement stmt = conn.createStatement()) {
    
            ResultSet rs = stmt.executeQuery(sql);
    
            while (rs.next()) {
                int mid = rs.getInt("memberID");
                int bid = rs.getInt("bookID");
                String rentDate = rs.getString("rentDate");
                String returnDate = rs.getString("returnDate");
                String dueDate = rs.getString("dueDate");
                
                
                ReturnedBooks returnedBook = new ReturnedBooks(mid, bid, rentDate, returnDate, dueDate);
                booksList.add(returnedBook);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching users: " + e.getMessage());
        }
    
        return booksList;
    }
    
    
    public static int findMostMember(ArrayList<ReturnedBooks> booksList) {
        if (booksList == null || booksList.isEmpty()) {
            return -1;
        }

        int mostMember = -1;
        int maxCount = 0;

        for (ReturnedBooks currentBook : booksList) {
            int currentMemberID = currentBook.getMemberID();
            int count = 0;
            
            for (ReturnedBooks book : booksList) {
                if (book.getMemberID() == currentMemberID) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                mostMember = currentMemberID;
            }
        }
        return mostMember;
    }
    
    
    public static int findMostMember(ArrayList<ReturnedBooks> booksList, LocalDate startDate, LocalDate endDate) {
        if (booksList == null || booksList.isEmpty()) {
            return -1;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        int mostMember = -1;
        int maxCount = 0;
        
        for (ReturnedBooks currentBook : booksList) {
            String rentDateString = currentBook.getRentDate();
            LocalDate rentDate = LocalDate.parse(rentDateString, formatter);
    
            if (rentDate == null || rentDate.isBefore(startDate) || rentDate.isAfter(endDate)) {
                continue;
            }
    
            int currentMemberID = currentBook.getMemberID();
            int count = 0;
    
            for (ReturnedBooks book : booksList) {
                String RentDateStr = book.getRentDate();
                LocalDate rentD = LocalDate.parse(RentDateStr, formatter);
    
                if (rentD != null && !rentD.isBefore(startDate) && !rentD.isAfter(endDate) &&
                    book.getMemberID() == currentMemberID) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                mostMember = currentMemberID;
            }
        }
        return mostMember;
    }
    
    
    public static int findMostBook(ArrayList<ReturnedBooks> booksList) {
        if (booksList == null || booksList.isEmpty()) {
            return -1;
        }

        int mostBook = -1;
        int maxCount = 0;

        for (ReturnedBooks currentBook : booksList) {
            int currentBookID = currentBook.getBookID();
            int count = 0;
            
            for (ReturnedBooks book : booksList) {
                if (book.getBookID() == currentBookID) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                mostBook = currentBookID;
            }
        }
        return mostBook;
    }
    
    
    public static int findMostBook(ArrayList<ReturnedBooks> booksList, LocalDate startDate, LocalDate endDate) {
        if (booksList == null || booksList.isEmpty()) {
            return -1;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
        Map<Integer, Integer> bookCountMap = new HashMap<>();
        for (ReturnedBooks book : booksList) {
            String rentDateString = book.getRentDate();
            LocalDate rentDate = LocalDate.parse(rentDateString, formatter);
    
            if (rentDate == null || rentDate.isBefore(startDate) || rentDate.isAfter(endDate)) {
                continue;
            }
    
            int bookID = book.getBookID();
            bookCountMap.put(bookID, bookCountMap.getOrDefault(bookID, 0) + 1);
        }
        int mostBook = -1;
        int maxCount = 0;
        for (Map.Entry<Integer, Integer> entry : bookCountMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostBook = entry.getKey();
            }
        }
        return mostBook;
    }
    
    
    public static int findMostHighSchoolBook(ArrayList<ReturnedBooks> booksList) {
        if (booksList == null || booksList.isEmpty()) {
            return -1;
        }
        
        int mostBook = -1;
        int maxCount = 0;
        
        for (ReturnedBooks currentBook : booksList) {
            int mid = currentBook.getMemberID();
            Members member = MembersController.getMemberById(mid);
            
            if (member != null && member.getEduStatus().equalsIgnoreCase("High School")) {
                
                int currentBookID = currentBook.getBookID();
                int count = 0;
                
                for (ReturnedBooks book : booksList) {
                    if (book.getBookID() == currentBookID) {
                        
                        int bookMemberID = book.getMemberID();
                        Members bookMember = MembersController.getMemberById(bookMemberID);
                        
                        if (bookMember != null && bookMember.getEduStatus().equalsIgnoreCase("High School")) {
                            count++;
                        }
                    }
                }
                if (count > maxCount) {
                    maxCount = count;
                    mostBook = currentBookID;
                }
            }
        }
        return mostBook;
    }
    
    
    public static int findMostHighSchoolBook(ArrayList<ReturnedBooks> booksList, LocalDate startDate, LocalDate endDate) {
        if (booksList == null || booksList.isEmpty()) {
            return -1;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
        Map<Integer, String> memberEduStatusMap = new HashMap<>();
        for (ReturnedBooks book : booksList) {
            int memberID = book.getMemberID();
            if (!memberEduStatusMap.containsKey(memberID)) {
                Members member = MembersController.getMemberById(memberID);
                if (member != null) {
                    memberEduStatusMap.put(memberID, member.getEduStatus());
                }
            }
        }
    
        Map<Integer, Integer> bookCountMap = new HashMap<>();
        for (ReturnedBooks book : booksList) {
            String rentDateString = book.getRentDate();
            LocalDate rentDate = LocalDate.parse(rentDateString, formatter);
    
            if (rentDate == null || rentDate.isBefore(startDate) || rentDate.isAfter(endDate)) {
                continue;
            }
    
            int memberID = book.getMemberID();
            String eduStatus = memberEduStatusMap.get(memberID);
            if (eduStatus != null && eduStatus.equalsIgnoreCase("High School")) {
                int bookID = book.getBookID();
                bookCountMap.put(bookID, bookCountMap.getOrDefault(bookID, 0) + 1);
            }
        }
    
        int mostBook = -1;
        int maxCount = 0;
        for (Map.Entry<Integer, Integer> entry : bookCountMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostBook = entry.getKey();
            }
        }
        return mostBook;
    }
    
    
    public static int findMostSecondaryBook(ArrayList<ReturnedBooks> booksList) {
        if (booksList == null || booksList.isEmpty()) {
            return -1;
        }
        
        int mostBook = -1;
        int maxCount = 0;
        
        for (ReturnedBooks currentBook : booksList) {
            int mid = currentBook.getMemberID();
            Members member = MembersController.getMemberById(mid);
            
            if (member != null && member.getEduStatus().equalsIgnoreCase("Secondary School")) {
                
                int currentBookID = currentBook.getBookID();
                int count = 0;
                
                for (ReturnedBooks book : booksList) {
                    if (book.getBookID() == currentBookID) {
                        
                        int bookMemberID = book.getMemberID();
                        Members bookMember = MembersController.getMemberById(bookMemberID);
                        
                        if (bookMember != null && bookMember.getEduStatus().equalsIgnoreCase("Secondary School")) {
                            count++;
                        }
                    }
                }
                if (count > maxCount) {
                    maxCount = count;
                    mostBook = currentBookID;
                }
            }
        }
        return mostBook;
    }
    
    
    public static int findMostSecondaryBook(ArrayList<ReturnedBooks> booksList, LocalDate startDate, LocalDate endDate) {
        if (booksList == null || booksList.isEmpty()) {
            return -1;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
        Map<Integer, String> memberEduStatusMap = new HashMap<>();
        for (ReturnedBooks book : booksList) {
            int memberID = book.getMemberID();
            if (!memberEduStatusMap.containsKey(memberID)) {
                Members member = MembersController.getMemberById(memberID);
                if (member != null) {
                    memberEduStatusMap.put(memberID, member.getEduStatus());
                }
            }
        }
    
        Map<Integer, Integer> bookCountMap = new HashMap<>();
        for (ReturnedBooks book : booksList) {
            String rentDateString = book.getRentDate();
            LocalDate rentDate = LocalDate.parse(rentDateString, formatter);
    
            if (rentDate == null || rentDate.isBefore(startDate) || rentDate.isAfter(endDate)) {
                continue;
            }
    
            int memberID = book.getMemberID();
            String eduStatus = memberEduStatusMap.get(memberID);
            if (eduStatus != null && eduStatus.equalsIgnoreCase("Secondary School")) {
                int bookID = book.getBookID();
                bookCountMap.put(bookID, bookCountMap.getOrDefault(bookID, 0) + 1);
            }
        }
    
        int mostBook = -1;
        int maxCount = 0;
        for (Map.Entry<Integer, Integer> entry : bookCountMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostBook = entry.getKey();
            }
        }
        return mostBook;
    }
    
    
    public static int findMostUniversityBook(ArrayList<ReturnedBooks> booksList) {
        if (booksList == null || booksList.isEmpty()) {
            return -1;
        }
        
        int mostBook = -1;
        int maxCount = 0;
        
        for (ReturnedBooks currentBook : booksList) {
            int mid = currentBook.getMemberID();
            Members member = MembersController.getMemberById(mid);
            
            if (member != null && member.getEduStatus().equalsIgnoreCase("University")) {
                
                int currentBookID = currentBook.getBookID();
                int count = 0;
                
                for (ReturnedBooks book : booksList) {
                    if (book.getBookID() == currentBookID) {
                        
                        int bookMemberID = book.getMemberID();
                        Members bookMember = MembersController.getMemberById(bookMemberID);
                        
                        if (bookMember != null && bookMember.getEduStatus().equalsIgnoreCase("University")) {
                            count++;
                        }
                    }
                }
                if (count > maxCount) {
                    maxCount = count;
                    mostBook = currentBookID;
                }
            }
        }
        return mostBook;
    }
    
    
    public static int findMostUniversityBook(ArrayList<ReturnedBooks> booksList, LocalDate startDate, LocalDate endDate) {
        if (booksList == null || booksList.isEmpty()) {
            return -1;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
        Map<Integer, String> memberEduStatusMap = new HashMap<>();
        for (ReturnedBooks book : booksList) {
            int memberID = book.getMemberID();
            if (!memberEduStatusMap.containsKey(memberID)) {
                Members member = MembersController.getMemberById(memberID);
                if (member != null) {
                    memberEduStatusMap.put(memberID, member.getEduStatus());
                }
            }
        }
    
        Map<Integer, Integer> bookCountMap = new HashMap<>();
        for (ReturnedBooks book : booksList) {
            String rentDateString = book.getRentDate();
            LocalDate rentDate = LocalDate.parse(rentDateString, formatter);
    
            if (rentDate == null || rentDate.isBefore(startDate) || rentDate.isAfter(endDate)) {
                continue;
            }
    
            int memberID = book.getMemberID();
            String eduStatus = memberEduStatusMap.get(memberID);
            if (eduStatus != null && eduStatus.equalsIgnoreCase("University")) {
                int bookID = book.getBookID();
                bookCountMap.put(bookID, bookCountMap.getOrDefault(bookID, 0) + 1);
            }
        }
    
        int mostBook = -1;
        int maxCount = 0;
        for (Map.Entry<Integer, Integer> entry : bookCountMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostBook = entry.getKey();
            }
        }
        return mostBook;
    }
    
    
    public static int findMostNotStudentBook(ArrayList<ReturnedBooks> booksList) {
        if (booksList == null || booksList.isEmpty()) {
            return -1;
        }
        
        int mostBook = -1;
        int maxCount = 0;
        
        for (ReturnedBooks currentBook : booksList) {
            int mid = currentBook.getMemberID();
            Members member = MembersController.getMemberById(mid);
            
            if (member != null && member.getEduStatus().equalsIgnoreCase("Not a student")) {
                
                int currentBookID = currentBook.getBookID();
                int count = 0;
                
                for (ReturnedBooks book : booksList) {
                    if (book.getBookID() == currentBookID) {
                        
                        int bookMemberID = book.getMemberID();
                        Members bookMember = MembersController.getMemberById(bookMemberID);
                        
                        if (bookMember != null && bookMember.getEduStatus().equalsIgnoreCase("Not a student")) {
                            count++;
                        }
                    }
                }
                if (count > maxCount) {
                    maxCount = count;
                    mostBook = currentBookID;
                }
            }
        }
        return mostBook;
    }
    
    
    public static int findMostNotStudentBook(ArrayList<ReturnedBooks> booksList, LocalDate startDate, LocalDate endDate) {
        if (booksList == null || booksList.isEmpty()) {
            return -1;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
        Map<Integer, String> memberEduStatusMap = new HashMap<>();
        for (ReturnedBooks book : booksList) {
            int memberID = book.getMemberID();
            if (!memberEduStatusMap.containsKey(memberID)) {
                Members member = MembersController.getMemberById(memberID);
                if (member != null) {
                    memberEduStatusMap.put(memberID, member.getEduStatus());
                }
            }
        }
    
        Map<Integer, Integer> bookCountMap = new HashMap<>();
        for (ReturnedBooks book : booksList) {
            String rentDateString = book.getRentDate();
            LocalDate rentDate = LocalDate.parse(rentDateString, formatter);
    
            if (rentDate == null || rentDate.isBefore(startDate) || rentDate.isAfter(endDate)) {
                continue;
            }
    
            int memberID = book.getMemberID();
            String eduStatus = memberEduStatusMap.get(memberID);
            if (eduStatus != null && eduStatus.equalsIgnoreCase("Not a student")) {
                int bookID = book.getBookID();
                bookCountMap.put(bookID, bookCountMap.getOrDefault(bookID, 0) + 1);
            }
        }
    
        int mostBook = -1;
        int maxCount = 0;
        for (Map.Entry<Integer, Integer> entry : bookCountMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostBook = entry.getKey();
            }
        }
        return mostBook;
    }
    
    /*
    public static void createPdf(JFrame frame) {
        String startDate = JOptionPane.showInputDialog("Start Date (YYYY-MM-DD):");
        String endDate = JOptionPane.showInputDialog("End Date (YYYY-MM-DD):");
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        
        try{
            LocalDate startD = LocalDate.parse(startDate,formatter);
            LocalDate endD = LocalDate.parse(endDate,formatter);
        }catch(DateTimeParseException ex){
            JOptionPane.showMessageDialog(frame, "The date format is wrong!","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        LocalDate startD = LocalDate.parse(startDate,formatter);
        LocalDate endD = LocalDate.parse(endDate,formatter);
        
        if (startDate != null && endDate != null) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save PDF");
            fileChooser.setSelectedFile(new java.io.File("statistics.pdf"));

            int tmid = findMostMember(ReturnedBooksController.getAllBooks(),startD,endD);
            int tbid = findMostBook(ReturnedBooksController.getAllBooks(),startD,endD);
            int ssbid = findMostSecondaryBook(ReturnedBooksController.getAllBooks(),startD,endD);
            int hsbid = findMostHighSchoolBook(ReturnedBooksController.getAllBooks(),startD,endD);
            int usbid = findMostUniversityBook(ReturnedBooksController.getAllBooks(),startD,endD);
            int nsbid = findMostNotStudentBook(ReturnedBooksController.getAllBooks(),startD,endD);
            
            Members member = MembersController.getMemberById(tmid);
            String gender = member.getGender();
            String nm = member.getName()+" "+member.getSurname();
            String eduStatu = member.getEduStatus();
            
            Books book = BooksController.getBookById(tbid);
            String title = book.getTitle();
            String author = book.getAuthor();
            String genre = book.getGenre();
            
            Books book1 = BooksController.getBookById(ssbid);
            String title1 = book1.getTitle();
            String author1 = book1.getAuthor();
            String genre1 = book1.getGenre();
            
            Books book2 = BooksController.getBookById(hsbid);
            String title2 = book2.getTitle();
            String author2 = book2.getAuthor();
            String genre2 = book2.getGenre();
            
            Books book3 = BooksController.getBookById(usbid);
            String title3 = book3.getTitle();
            String author3 = book3.getAuthor();
            String genre3 = book3.getGenre();
            
            Books book4 = BooksController.getBookById(nsbid);
            String title4 = book4.getTitle();
            String author4 = book4.getAuthor();
            String genre4 = book4.getGenre();
            
            int userSelection = fileChooser.showSaveDialog(frame);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                String dosyaYolu = fileChooser.getSelectedFile().getAbsolutePath();

                try {
                    Document document = new Document();
                    PdfWriter.getInstance(document, new FileOutputStream(dosyaYolu));
                    document.open();
                    
                    document.add(new Paragraph("Date: "+LocalDate.now()));
                    document.add(new Paragraph("Administrator: "+UsersController.getUserByUserName(Users.thisuser).getName()+" "
                            +UsersController.getUserByUserName(Users.thisuser).getSurname()));
                    document.add(new Paragraph("\nDate Range: " + startDate + " - " + endDate));
                    
                    document.add(new Paragraph("-----------------------------------------------------------------------------------------------------------------------------"));
                    document.add(new Paragraph("The member who rents the most books: "+tmid+" - "+gender+" - "+nm+" - "+eduStatu));
                    document.add(new Paragraph("\nThe most rented book: "+tbid+" - "+title+" - "+author+" - "+genre));
                    document.add(new Paragraph("\nThe book that secondary school students rent the most: "+ssbid+" - "+title1+" - "+author1+" - "+genre1));
                    document.add(new Paragraph("\nThe book that high school students rent the most: "+hsbid+" - "+title2+" - "+author2+" - "+genre2));
                    document.add(new Paragraph("\nThe book that university students rent the most: "+usbid+" - "+title3+" - "+author3+" - "+genre3));
                    document.add(new Paragraph("\nThe book that non-students rent the most: "+nsbid+" - "+title4+" - "+author4+" - "+genre4));
                    document.add(new Paragraph("-----------------------------------------------------------------------------------------------------------------------------"));
                    document.add(new Paragraph("All rentals:"));
                    document.add(new Paragraph("   "));
                    try (Connection conn = DBConnect.connect()) {
                        if (conn != null) {
                            String sql = "SELECT * FROM returnedBooks WHERE rentDate BETWEEN ? AND ?";
                            PreparedStatement stmt = conn.prepareStatement(sql);
                            stmt.setString(1, startDate);
                            stmt.setString(2, endDate);
                            
                            ResultSet rs = stmt.executeQuery();
                            int bnumber=0;
                            while (rs.next()) {
                                int mid = rs.getInt("memberID");
                                int bid = rs.getInt("bookID");
                                document.add(new Paragraph("Member: "+mid+" - "+MembersController.getMemberById(mid).getName()+" "+MembersController.getMemberById(mid).getSurname()));
                                document.add(new Paragraph("               TC: "+MembersController.getMemberById(mid).getTc()+" - "+MembersController.getMemberById(mid).getDob()+" - "+
                                        MembersController.getMemberById(mid).getEduStatus()+" - Phone Number: "+MembersController.getMemberById(mid).getPhoneNum()));
                                document.add(new Paragraph("Book: "+bid+" - "+BooksController.getBookById(bid).getTitle()+" - "+BooksController.getBookById(bid).getAuthor()+" - "+
                                        BooksController.getBookById(bid).getReleaseYear()+" - "+BooksController.getBookById(bid).getGenre()));
                                String returndate = "";
                                if(rs.getString("returnDate")==null){
                                    returndate = "It has not yet been returned.";
                                }else{
                                    returndate = rs.getString("returnDate");
                                }
                                document.add(new Paragraph("Rent Date: " + rs.getString("rentDate")+"    /    "+"Due Date: " + rs.getString("dueDate")+"    /    "+"Return Date: " + returndate));
                                document.add(new Paragraph("-----------------------------------------------------------------------------------------------------------------------------"));
                                bnumber++;
                            }
                            document.add(new Paragraph("Total rentals: "+bnumber));
                        } else {
                            JOptionPane.showMessageDialog(frame, "Database connection could not be provided.");
                            return;
                        }
                    }

                    document.close();
                    JOptionPane.showMessageDialog(frame, "The PDF was saved successfully:" + dosyaYolu);

                    java.awt.Desktop.getDesktop().open(new java.io.File(dosyaYolu));
                } catch (IOException | DocumentException | SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(frame, "An error has occurred: " + ex.getMessage());
                }
            } else {
                JOptionPane.showMessageDialog(frame, "The recording process has been canceled.");
            }
        } else {
            JOptionPane.showMessageDialog(frame, "The date range has not been entered!");
        }
    }
    */
    
    
    
    
}
