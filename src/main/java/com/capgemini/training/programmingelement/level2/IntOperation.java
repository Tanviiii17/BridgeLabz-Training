
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Creating a class to perform integer operations
public class IntOperation {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking three integer values as user input
        System.out.print("Enter value of a: ");
        int a = input.nextInt();

        System.out.print("Enter value of b: ");
        int b = input.nextInt();

        System.out.print("Enter value of c: ");
        int c = input.nextInt();

        // Performing the first integer operation
        int result1 = a + b * c;

        // Performing the second integer operation
        int result2 = a * b + c;

        // Checking division by zero
        if (b == 0) {
            System.out.println("Division by zero is not possible.");
        } else {

            // Performing the third integer operation
            int result3 = c + a / b;

            // Performing the fourth integer operation
            int result4 = a % b + c;

            // Displaying all results
            System.out.println("The results of Int Operations are:");
            System.out.println("a + b * c = " + result1);
            System.out.println("a * b + c = " + result2);
            System.out.println("c + a / b = " + result3);
            System.out.println("a % b + c = " + result4);
        }

        input.close();
    }
}
