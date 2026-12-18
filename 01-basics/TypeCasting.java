// Show one widening and one narrowing conversion.

public class TypeCasting {
    public static void main(String[] args) {
        // Widening (implicit): smaller type -> larger type, done automatically, no data lost
        int marks = 23;
        double marksAsDouble = marks;
        System.out.printf("Widening: int %d -> double %.2f%n", marks, marksAsDouble);

        // Narrowing (explicit): larger type -> smaller type, needs a cast, data can be lost
        double average = 12.45;
        int averageAsInt = (int) average;
        System.out.println("Narrowing: double " + average + " -> int " + averageAsInt);

        // Narrowing with overflow: the value does not fit in a byte (-128 to 127)
        int bigNumber = 129;
        byte smallNumber = (byte) bigNumber;
        System.out.println("Overflow: int " + bigNumber + " -> byte " + smallNumber);
    }
}
// Output
// Widening: int 23 -> double 23.00
// Narrowing: double 12.45 -> int 12
// Overflow: int 130 -> byte -126