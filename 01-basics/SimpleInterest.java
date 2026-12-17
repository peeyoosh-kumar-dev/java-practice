// Read principal, rate and time, then print the simple interest.

import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Principal = ");
        double principal = sc.nextDouble();
        System.out.print("Enter the Rate = ");
        double rate = sc.nextDouble();
        System.out.print("Enter the Time = ");
        double time = sc.nextDouble();

        System.out.println("-----");
        double simpleInterest = (principal * rate * time) / 100;
        System.out.printf("Simple Interest = %.2f%n", simpleInterest);
        sc.close();
    }
}
// Output
// Enter the Principal = 34277
// Enter the Rate = 4.6
// Enter the Time = 5.3
// -----
// Simple Interest = 8356.73