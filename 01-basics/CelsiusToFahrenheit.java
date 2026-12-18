// Convert a temperature from Celsius to Fahrenheit.

import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius(°C) = ");
        double celsius = sc.nextDouble();

        double fahrenheit = celsius * 9 / 5 + 32;

        System.out.printf("Entered temperature = %.2f°C%n", celsius);
        System.out.printf("Temperature in Fahrenheit = %.2f°F%n", fahrenheit);
        sc.close();
    }
}
// Output 1
// Enter temperature in Celsius(°C) = 0
// Entered temperature = 0.00°C
// Temperature in Fahrenheit = 32.00°F

// Output 2
// Enter temperature in Celsius(°C) = -10
// Entered temperature = -10.00°C
// Temperature in Fahrenheit = 14.00°F

// Output 3
// Enter temperature in Celsius(°C) = 34
// Entered temperature = 34.00°C
// Temperature in Fahrenheit = 93.20°F