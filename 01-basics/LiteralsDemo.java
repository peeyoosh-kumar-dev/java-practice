// Print integer, long, float, double, char, boolean and binary literals.

/**
 * This class prints one literal of each basic type.
 */
public class LiteralsDemo {

    /**
     * Declares one variable per literal type and prints each with a label.
     *
     * @param args command-line arguments (not used here)
     */
    public static void main(String[] args) {
        int studentCount = 120;
        long worldPopulation = 8_100_000_000L; // L is needed: this value is too big for int
        float temperature = 36.6f;             // f is needed: decimals are double by default
        double piValue = 3.14159265359;
        char grade = 'A';                      // single quotes, one character only
        boolean isJavaFun = true;              // lowercase, no quotes
        int binaryValue = 0b1010;              // 0b prefix, this is 10 in decimal

        System.out.println("Integer: " + studentCount);
        System.out.println("Long: " + worldPopulation);
        System.out.println("Float: " + temperature);
        System.out.println("Double: " + piValue);
        System.out.println("Char: " + grade);
        System.out.println("Boolean: " + isJavaFun);
        System.out.println("Binary 0b1010 in decimal: " + binaryValue);
    }
}
// Output
// Integer: 120
// Long: 8100000000
// Float: 36.6
// Double: 3.14159265359
// Char: A
// Boolean: true
// Binary 0b1010 in decimal: 10