// Read the radius and print the area of a circle.

import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Radius = ");
        double radius = sc.nextDouble();
        double area = Math.PI * radius * radius;
        System.out.printf("Area of Circle = %.2f%n", area);
        sc.close();
    }
}
// Output
// Enter the Radius = 5
// Area of Circle = 78.54