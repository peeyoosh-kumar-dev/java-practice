// Read marks of 5 subjects and print the total and average.

import java.util.Scanner;

public class AverageMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of mathematics = ");
        double mathematics = sc.nextDouble();
        System.out.print("Enter marks of physics = ");
        double physics = sc.nextDouble();
        System.out.print("Enter marks of chemistry = ");
        double chemistry = sc.nextDouble();
        System.out.print("Enter marks of history = ");
        double history = sc.nextDouble();
        System.out.print("Enter marks of psychology = ");
        double psychology = sc.nextDouble();

        int subCount = 5;
        if (mathematics >= 0 && mathematics <= 100 &&
                physics >= 0 && physics <= 100 &&
                chemistry >= 0 && chemistry <= 100 &&
                history >= 0 && history <= 100 &&
                psychology >= 0 && psychology <= 100) {
            double total = mathematics + physics + chemistry + history + psychology;
            double avg = total / subCount;
            System.out.printf("Total marks = %.2f%n", total);
            System.out.printf("Average marks = %.2f%n", avg);
        } else {
            System.out.println("Wrong input! Marks range must be 0 and 100.");
        }
        sc.close();
    }
}
// Output 1
// Enter marks of mathematics = 34.6
// Enter marks of physics = 98.7
// Enter marks of chemistry = 65.6
// Enter marks of history = 77.8
// Enter marks of psychology = 43
// Total marks = 319.70
// Average marks = 63.94

// Output 2
// Enter marks of mathematics = 10
// Enter marks of physics = 10
// Enter marks of chemistry = 123
// Enter marks of history = 444
// Enter marks of psychology = -43
// Wrong input! Marks range must be 0 and 100.