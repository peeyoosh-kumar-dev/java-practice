// Declare one variable of each of the 8 primitive types and print them.

public class DataTypes {
    public static void main(String[] args) {

        // byte: Stores whole numbers from -128 to 127.
        byte maxByteValue = 127;
        System.out.println("Byte = " + maxByteValue);

        // short: Stores whole numbers from -32,768 to 32,767.
        short itemCount = 32000;
        System.out.println("Short = " + itemCount);

        // int: Stores whole numbers from -2,147,483,648 to 2,147,483,647.
        int minIntValue = -2147483648;
        System.out.println("Integer = " + minIntValue);

        // long: Stores whole numbers from -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807.
        long accountId = 916685737L;
        System.out.println("Long = " + accountId);

        // float: Stores decimal numbers with approximately 6–7 decimal digits of precision.
        float temperature = 98.5f;
        System.out.println("Float = " + temperature + " Fahrenheit");

        // double: Stores decimal numbers with approximately 15–16 decimal digits of precision.
        double distanceInKm = 75.434;
        System.out.println("Double = " + distanceInKm + " km");

        // char: Stores a single Unicode character (0 to 65,535).
        char firstInitial = 'P';
        System.out.println("Character = " + firstInitial);

        // boolean: Stores only true or false.
        boolean isLearningJava = true;
        System.out.println("Boolean = " + isLearningJava);
    }
}

// Output
// Byte = 127
// Short = 32000
// Integer = -2147483648
// Long = 916685737
// Float = 98.5 Fahrenheit
// Double = 75.434 km
// Character = P
// Boolean = true