// Read two integers and print their sum.

import java.util.Scanner;

public class AddTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st number = ");
        int num1 = sc.nextInt();
        System.out.print("Enter 2nd number = ");
        int num2 = sc.nextInt();
        int sum = num1 + num2;
        System.out.println("Sum of two numbers = " + sum);
        sc.close();
    }
}
// Output
// Enter 1st number = 23
// Enter 2nd number = 11
// Sum of two numbers = 34