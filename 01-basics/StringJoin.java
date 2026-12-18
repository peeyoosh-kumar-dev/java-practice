// Join text and numbers using + and observe how the order changes the output.

/**
 * This class shows how the + operator behaves when numbers and text are mixed.
 */
public class StringJoin {

    /**
     * Prints three joins that use the same values in a different order.
     *
     * @param args command-line arguments (not used here)
     */
    public static void main(String[] args) {
        // Java reads + from left to right. Number + String gives a String, so 20 is joined as text.
        System.out.println("Number first: " + (10 + "java" + 20));

        // "java" + 10 is already a String, so 20 is joined as text too, not added to 10.
        System.out.println("Text first: " + ("java" + 10 + 20));

        // 10 + 20 are both numbers, so they are added first. Then "java" is joined.
        System.out.println("Two numbers first: " + (10 + 20 + "java"));

        // Extra: the numbers are added until the String appears, then everything is joined.
        System.out.println("Extra 1: " + (10 + 20 + "java" + 10 + 20));

        // Extra: 1 + 2 = 3, then 3 + "3" = "33", and 4 * 5 = 20 is done first (* before +).
        System.out.println("Extra 2: " + (1 + 2 + "3" + 4 * 5));
    }
}
// Output
// Number first: 10java20
// Text first: java1020
// Two numbers first: 30java
// Extra 1: 30java1020
// Extra 2: 3320