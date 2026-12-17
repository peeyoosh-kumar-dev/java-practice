// Swap two numbers without a third variable.

import java.util.Scanner;

public class SwapWithoutTemp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st number = ");
        int num1 = sc.nextInt();
        System.out.print("Enter 2nd number = ");
        int num2 = sc.nextInt();

        System.out.println("Before Swap");
        System.out.println("num1 = " + num1 + ", num2 = " + num2);

        num1 = num1 + num2;
        num2 = num1 - num2;
        num1 = num1 - num2;

        System.out.println("After Swap");
        System.out.println("num1 = " + num1 + ", num2 = " + num2);
        sc.close();
    }
}
// Output
// Enter 1st number = 77
// Enter 2nd number = 56
// Before Swap
// num1 = 77, num2 = 56
// After Swap
// num1 = 56, num2 = 77