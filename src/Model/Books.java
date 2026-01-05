package Model;

public class Books {
    
    private int id;
    private String title;
    private String author;
    private String releaseYear;
    private String genre;
    private String numberOfPage;
    private int stock;
    private String preface;
    
    public Books(int id, String title, String author, String releaseYear, String genre, String numberOfPage, int stock, String preface) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.releaseYear = releaseYear;
        this.genre = genre;
        this.numberOfPage = numberOfPage;
        this.stock = stock;
        this.preface = preface;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getReleaseYear() {
        return releaseYear;
    }

    public String getGenre() {
        return genre;
    }

    public String getNumberOfPage() {
        return numberOfPage;
    }

    public int getStock() {
        return stock;
    }

    public String getPreface() {
        return preface;
    }

    public int getId() {
        return id;
    }
    
    
    
    
    
    
    
    
    
    
}
