import java.util.ArrayList;

public class Product {
    private String productName;
    private double price;
    private int quantity;

    public Product(String productName, double price, int quantity) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        if (price < 0 || quantity < 0) {
            throw new IllegalArgumentException("Price and quantity cannot be negative.");
        }
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getLineTotal() {
        return price * quantity;
    }

    public void addToCart(ArrayList<Product> cart) {
        if (cart.contains(this)) {
            System.out.println(productName + " is already in the cart.");
            return;
        }
        cart.add(this);
        System.out.println("Added to cart: " + productName + " (quantity " + quantity + ")");
    }

    public void removeFromCart(ArrayList<Product> cart) {
        if (cart.remove(this)) {
            System.out.println("Removed from cart: " + productName);
        } else {
            System.out.println(productName + " is not in the cart, so nothing was removed.");
        }
    }

    public void displayProductInfo() {
        System.out.printf("%-12s %9.2f %5d %12.2f%n", productName, price, quantity, getLineTotal());
    }
}
