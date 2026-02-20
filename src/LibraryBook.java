public class LibraryBook {
    private String bookTitle;
    private String author = "Unknown";
    private int pages = 1;
    public LibraryBook(String bookTitle, String author, int pages) {
        this.bookTitle = bookTitle;
        this.author = author;
        if (pages > 0) this.pages = pages;
        else System.out.print("Invalid value");
    }
    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }
    public String getBookTitle() {
        return bookTitle;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public String getAuthor() {
        return author;
    }
    public void setPages(int pages) {
        if (pages > 0) this.pages = pages;
        else System.out.print("Invalid value");
    }
    public int getPages() {
        return pages;
    }
    public boolean isThick() {
        if (pages > 500) return true;
        else return false;
    }
}
