public class Product {
    int productID;
    String name;
    double price;
    public Product(int productID, String name, double price) {
        this.productID = productID;
        this.name = name;
        this.price = price;
    }
    public void displayProductDetails() {
        System.out.println("Product ID: " + productID + "\nName: " + name + "\nPrice: " + price);
    }
}