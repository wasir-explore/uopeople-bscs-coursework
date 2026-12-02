import java.util.Scanner;

public class MenuTracker {
    static final int DAYS = 3;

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

    static void printTable(int[][] table) {
        int n = table[0].length;
        System.out.printf("%-8s", "");
        for (int c = 0; c < n; c++) {
            System.out.printf("%10s", "Item " + (c + 1));
        }
        System.out.println();
        for (int r = 0; r < table.length; r++) {
            System.out.printf("%-8s", "Day " + (r + 1));
            for (int c = 0; c < n; c++) {
                System.out.printf("%10d", table[r][c]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ---- Q1: record Day 1 prices ----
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

        // ---- Q2(a): Day 1 statistics ----
        int min = day1[0];
        int max = day1[0];
        long sum = 0;
        for (int price : day1) {
            if (price < min) min = price;
            if (price > max) max = price;
            sum += price;
        }
        double average = (double) sum / n;

        System.out.println();
        System.out.println("Day 1 statistics:");
        System.out.println("  Minimum = " + min);
        System.out.println("  Maximum = " + max);
        System.out.printf("  Average = %.2f%n", average);

        // ---- Q2(b): 3 x n table, Day 1 copied into row 0 ----
        int[][] pricesByDay = new int[DAYS][n];
        for (int c = 0; c < n; c++) {
            pricesByDay[0][c] = day1[c];
        }

        System.out.println();
        System.out.println("pricesByDay before updates (Day 2 and Day 3 are 0 until entered):");
        printTable(pricesByDay);

        // ---- Q2(c): update cells with bounds checking ----
        String again = "y";
        while (again.equalsIgnoreCase("y")) {
            System.out.println();
            int day = readInt(scanner, "Enter the day to update (1-" + DAYS + "): ", 1, DAYS);
            int item = readInt(scanner, "Enter the item number to update (1-" + n + "): ", 1, n);
            int price = readInt(scanner, "Enter the new price (1-10000): ", 1, 10000);

            int old = pricesByDay[day - 1][item - 1];
            pricesByDay[day - 1][item - 1] = price;
            System.out.println("Updated Day " + day + ", Item " + item + ": " + old + " -> " + price);

            System.out.print("Update another cell? (y/n): ");
            again = scanner.nextLine().trim();
        }

        System.out.println();
        System.out.println("pricesByDay after updates:");
        printTable(pricesByDay);

        // ---- Q2(b): copy row 0 into a separate 1D array ----
        int[] DayOne = new int[n];
        for (int c = 0; c < n; c++) {
            DayOne[c] = pricesByDay[0][c];
        }
        System.out.println();
        System.out.print("DayOne array (copy of row 1):");
        for (int value : DayOne) {
            System.out.print(" " + value);
        }
        System.out.println();
        // ---- Q3(a): linear search on DayOne ----
        System.out.println();
        int target = readInt(scanner, "Enter a price to search for (1-10000): ", 1, 10000);
        int matches = 0;
        StringBuilder found = new StringBuilder();
        for (int i = 0; i < DayOne.length; i++) {
            if (DayOne[i] == target) {
                if (matches > 0) found.append(", ");
                found.append(i);
                matches++;
            }
        }
        if (matches == 0) {
            System.out.println("Price " + target + ": not found");
        } else {
            System.out.println("Price " + target + " found at index/indices (0-based): " + found
                    + " (" + matches + (matches == 1 ? " match)" : " matches)"));
        }

        // ---- Q3(b): bubble sort on DayOne (ascending) with swap count ----
        int swaps = 0;
        for (int pass = 0; pass < DayOne.length - 1; pass++) {
            boolean swapped = false;
            for (int j = 0; j < DayOne.length - 1 - pass; j++) {
                if (DayOne[j] > DayOne[j + 1]) {
                    int temp = DayOne[j];
                    DayOne[j] = DayOne[j + 1];
                    DayOne[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        System.out.println();
        System.out.print("DayOne sorted ascending:");
        for (int value : DayOne) {
            System.out.print(" " + value);
        }
        System.out.println();
        System.out.println("Total swaps performed: " + swaps);
        scanner.close();
    }
}
