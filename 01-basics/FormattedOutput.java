// Print a price with 2 decimal places using printf.

/**
 * This class prints prices with exactly 2 decimal places.
 */
public class FormattedOutput {

    /**
     * Prints a few prices using printf with the %.2f format.
     *
     * @param args command-line arguments (not used here)
     */
    public static void main(String[] args) {
        double laptopPrice = 49999.5;
        double pencilPrice = 5;
        double longPrice = 1234.5678;

        // %.2f means: a decimal number with 2 digits after the point. %n is a new line.
        System.out.printf("Laptop price: %.2f%n", laptopPrice);
        System.out.printf("Pencil price: %.2f%n", pencilPrice);
        // The value is rounded, not cut: 1234.5678 becomes 1234.57.
        System.out.printf("Long price: %.2f%n", longPrice);
    }
}
// Output
// Laptop price: 49999.50
// Pencil price: 5.00
// Long price: 1234.57