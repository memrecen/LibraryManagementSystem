package Model;

import java.util.Date;

public class RentedBooks {
    
    private int memberID;
    private int bookID;
    private String rentDate;
    private String dueDate;
    private int isReturned;

    public RentedBooks(int memberID, int bookID, String rentDate, String dueDate) {
        this.memberID = memberID;
        this.bookID = bookID;
        this.rentDate = rentDate;
        this.dueDate = dueDate;
    }

    public int getMemberID() {
        return memberID;
    }

    public int getBookID() {
        return bookID;
    }

    public String getRentDate() {
        return rentDate;
    }

    public String getDueDate() {
        return dueDate;
    }
    
    
    
    
}
