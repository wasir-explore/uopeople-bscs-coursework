import java.util.Scanner;

public class MenuTracker {

    /**
     * Reads one whole number between min and max (inclusive). Only this value is
     * re-prompted when the entry is bad. The finally block runs after every attempt.
     */
    static int readInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            String line = "";
            try {
                System.out.print(prompt);
                line = scanner.nextLine().trim();
                int value = Integer.parseInt(line);
                if (value < min || value > max) {
                    throw new IllegalArgumentException(
                            "Out of range: " + value + " must be between " + min + " and " + max + ".");
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: \"" + line
                        + "\" is not a single whole number. Please try again.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + " Please try again.");
            } finally {
                System.out.println("Input attempt finished.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== College Canteen Menu Tracker ===");
        int n = readInt(scanner, "Enter the number of items (1-100): ", 1, 100);

        int[] day1 = new int[n];
        for (int i = 0; i < n; i++) {
            day1[i] = readInt(scanner, "Enter Day 1 price for item " + (i + 1) + " (1-10000): ", 1, 10000);
        }

        System.out.println();
        System.out.println("Day 1 price list:");
        for (int i = 0; i < n; i++) {
            System.out.println("  Item " + (i + 1) + ": " + day1[i]);
        }
        scanner.close();
    }
}
