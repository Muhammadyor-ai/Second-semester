package problems6;

public class DigitalProduct extends TaxableProduct {
    private String downloadUrl;
    public DigitalProduct(String name, double price, String downloadUrl) {
        super(name, price);
        this.downloadUrl = downloadUrl;
    }
    @Override
    public void print() {
        double tax = calculateTax();
        double total = price + tax;
        System.out.printf("Product: %s  Price: $%.2f  Tax: $%.2f  Total: $%.2f  URL: %s%n", name, price, tax, total, downloadUrl);
    }
}