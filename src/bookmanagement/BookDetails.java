package bookmanagement;

public class BookDetails extends Book {
    public BookDetails(int bookid, String title, String author, String category, String status) {
        super(bookid, title, author, category, status);
    }

    @Override
    public String getInfo() {
        return "Book: " + title + " | Author: " + author + " | Category: " + category + " | Status: " + status;
    }
}