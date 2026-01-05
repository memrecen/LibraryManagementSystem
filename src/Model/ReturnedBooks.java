package Model;

public class ReturnedBooks {
    
    private int memberID;
    private int bookID;
    private String rentDate;
    private String returnDate;
    private String dueDate;

    public ReturnedBooks(int memberID, int bookID, String rentDate, String returnDate, String dueDate) {
        this.memberID = memberID;
        this.bookID = bookID;
        this.rentDate = rentDate;
        this.returnDate = returnDate;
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

    public String getReturnDate() {
        return returnDate;
    }

    public String getDueDate() {
        return dueDate;
    }
    
    
    
    
    
    
    
    
}
