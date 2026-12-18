// Read a character and print its numeric (ASCII) value.

import java.util.Scanner;

public class CharToAscii {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a character = ");
        char charcter = scanner.next().charAt(0);

        int asciiValue = charcter;// widening: char -> int, no cast needed

        System.out.println("'" + charcter + "' --> ASCII value = " + asciiValue);
        scanner.close();
    }
}
// Output 1
// Enter a character = p
// 'p' --> ASCII value = 112

// Output 2
// Enter a character = 0
// '0' --> ASCII value = 48

// Output 3
// Enter a character = U
// 'U' --> ASCII value = 85

// Output 4
// Enter a character = &
// '&' --> ASCII value = 38

// Output 5
// Enter a character = _
// '_' --> ASCII value = 95