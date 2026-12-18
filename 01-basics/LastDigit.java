// Read a number and print its last digit.

import java.util.Scanner;

public class LastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number = ");
        int num = sc.nextInt();

        int lastDigit = Math.abs(num % 10);
        System.out.println("Last digit of " + num + " = " + lastDigit);
        sc.close();
    }
}
// Output 1
// Enter the number = 67465878
// Last digit of 67465878 = 8

// Output 2
// Enter the number = 1000
// Last digit of 1000 = 0

// Output 3
// Enter the number = -34532
// Last digit of -34532 = 2

// Output 4
// Enter the number = 2
// Last digit of 2 = 2

// Output 5
// Enter the number = 0
// Last digit of 0 = 0