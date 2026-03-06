public class Clothing extends Product {
    String size;
    String color;
    public Clothing(int productID, String name, double price, String size, String color) {
        super(productID, name, price);
        this.size = size;
        this.color = color;
    }
    public void checkSizeAvailability() {
        System.out.println("Size available: " + size + "\nColor: " + color);
    }
}