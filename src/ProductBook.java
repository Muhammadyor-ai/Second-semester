public class ProductBook extends Product {
    String author;
    String ISBN;
    public ProductBook(int productID, String name, double price, String author, String ISBN) {
        super(productID, name, price);
        this.author = author;
        this.ISBN = ISBN;
    }
    public void getAuthorInfo() {
        System.out.println("Author: " + author + "\nISBN: " + ISBN);
    }
}