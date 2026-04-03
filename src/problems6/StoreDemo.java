package problems6;

public class StoreDemo {
    public static void main(String[] args) {
        Printable[] items = {
                new Product("Book", 20.00),
                new TaxableProduct("Laptop", 1000.00),
                new DigitalProduct("E-Book", 15.00, "http://download.com/ebook"),
                new TaxableProduct("Phone", 800.00),
                new DigitalProduct("Software", 50.00, "http://download.com/software")
        };
        double totalTax = 0;
        for (Printable item : items) {
            item.print();
            if (item instanceof Taxable) {
                Taxable taxableItem = (Taxable) item;
                totalTax += taxableItem.calculateTax();
            }
        }
        System.out.printf("%nTotal tax collected: $%.2f%n", totalTax);
    }
}