// Read a name and age using Scanner and print them.

import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name = ");
        String name = sc.nextLine();
        System.out.print("Enter Age = ");
        int age = sc.nextInt();
        System.out.println("Result");
        System.out.println(name);
        System.out.println(age);
        sc.close();
    }
}
// Output
// Enter Name = Peeyoosh
// Enter Age = 23
// Result
// Peeyoosh
// 23