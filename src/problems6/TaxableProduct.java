package problems6;

public class TaxableProduct extends Product implements Taxable {
    public TaxableProduct(String name, double price) {
        super(name, price);
    }
    @Override
    public double calculateTax() {
        return price * TAX_RATE;
    }
    @Override
    public void print() {
        double tax = calculateTax();
        double total = price + tax;
        System.out.printf("Product: %s  Price: $%.2f  Tax: $%.2f  Total: $%.2f%n", name, price, tax, total);
    }
}