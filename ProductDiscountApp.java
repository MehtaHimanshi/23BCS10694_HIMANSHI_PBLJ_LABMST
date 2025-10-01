import java.util.HashMap;
class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String message) {
        super(message);
    }
}
public class ProductDiscountApp {
    private HashMap<String, Double> products = new HashMap<>();
    public void addProduct(String productId, double price) {
        products.put(productId, price);
    }
    public void applyDiscount(String productId, double discountPercentage)
            throws ProductNotFoundException {
        if (!products.containsKey(productId)) {
            throw new ProductNotFoundException("Product ID not found!");
        }
        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Discount percentage must be between 0 and 100!");
        }
        double oldPrice = products.get(productId);
        double newPrice = oldPrice - (oldPrice * discountPercentage / 100);
        products.put(productId, newPrice);
        System.out.println("New price for " + productId + ": $" + newPrice);
    }
    public static void main(String[] args) {
        ProductDiscountApp app = new ProductDiscountApp();
        app.addProduct("P001", 50.0);
        app.addProduct("P002", 100.0);
        System.out.println("Adding products: P001=$50.0, P002=$100.0");
        try {
            System.out.println("Applying 20% discount to P001...");
            app.applyDiscount("P001", 20.0);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            System.out.println("Applying 150% discount to P002...");
            app.applyDiscount("P002", 150.0);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            System.out.println("Applying discount to P999...");
            app.applyDiscount("P999", 10.0);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
