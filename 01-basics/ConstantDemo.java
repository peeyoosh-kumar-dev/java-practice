// Use a final variable for PI and print the circumference of a circle.

import java.util.Scanner;

public class ConstantDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final double PI = 3.14159;
        System.out.print("Enter the radius of circle = ");
        double radius = scanner.nextDouble();

        double circumference = 2 * PI * radius;

        System.out.printf("Circumference of the circle = %.2f%n", circumference);
        scanner.close();
    }
}
// Output
// Enter the radius of circle = 10
// circumference of the circle = 62.83