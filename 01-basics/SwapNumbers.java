// Swap two numbers using a third variable.

import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st number = ");
        int num1 = sc.nextInt();
        System.out.print("Enter 2nd number = ");
        int num2 = sc.nextInt();

        System.out.println("Before Swap");
        System.out.println("num1 = " + num1 + ", num2 = " + num2);

        int temp = num1;
        num1 = num2;
        num2 = temp;

        System.out.println("After Swap");
        System.out.println("num1 = " + num1 + ", num2 = " + num2);
        sc.close();
    }
}
// Output
// Enter 1st number = 33
// Enter 2nd number = 55
// Before Swap
// num1 = 33, num2 = 55
// After Swap
// num1 = 55, num2 = 33