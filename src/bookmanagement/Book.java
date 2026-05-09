package bookmanagement;

public class Book {
    protected int bookid;
    protected String title, author, category, status;

    public Book(int bookid, String title, String author, String category, String status) {
        this.bookid = bookid;
        this.title = title;
        this.author = author;
        this.category = category;
        this.status = status;
    }

    public String getInfo() {
        return title + " by " + author;
    }
}
