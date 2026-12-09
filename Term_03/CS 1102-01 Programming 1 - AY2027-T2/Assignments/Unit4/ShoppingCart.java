import java.lang.ref.WeakReference;
import java.util.ArrayList;

public class ShoppingCart {

    static void printSummary(ArrayList<Product> cart) {
        System.out.printf("%-12s %9s %5s %12s%n", "Product", "Price", "Qty", "Subtotal");
        double grandTotal = 0;
        for (Product item : cart) {
            item.displayProductInfo();
            grandTotal += item.getLineTotal();
        }
        System.out.printf("%-12s %28.2f%n", "Grand total", grandTotal);
    }

    public static void main(String[] args) {
        ArrayList<Product> cart = new ArrayList<>();

        Product laptop = new Product("Laptop", 899.99, 1);
        Product headphones = new Product("Headphones", 79.50, 2);
        Product mouse = new Product("Mouse", 24.99, 3);
        Product keyboard = new Product("Keyboard", 49.00, 1);

        System.out.println("=== Adding products to the cart ===");
        laptop.addToCart(cart);
        headphones.addToCart(cart);
        mouse.addToCart(cart);
        keyboard.addToCart(cart);
        System.out.println("Items in cart: " + cart.size());

        System.out.println();
        System.out.println("=== Removing a product ===");
        mouse.removeFromCart(cart);
        System.out.println("Items in cart: " + cart.size());

        System.out.println();
        System.out.println("=== Final cart summary ===");
        printSummary(cart);

        System.out.println();
        System.out.println("=== Object lifecycle check ===");
        WeakReference<Product> tracker = new WeakReference<>(mouse);
        mouse = null;
        System.gc();
        System.out.println("Mouse object reclaimed: " + (tracker.get() == null));
    }
}
