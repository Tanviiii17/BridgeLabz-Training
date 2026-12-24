
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Creating a class to perform double operations
public class DoubleOpt {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking three double values as user input
        System.out.print("Enter value of a: ");
        double a = input.nextDouble();

        System.out.print("Enter value of b: ");
        double b = input.nextDouble();

        System.out.print("Enter value of c: ");
        double c = input.nextDouble();

        // Performing the first double operation
        double result1 = a + b * c;

        // Performing the second double operation
        double result2 = a * b + c;

        // Performing the third and fourth operations
        double result3 = c + a / b;
        double result4 = a % b + c;

        // Displaying all results
        System.out.println("The results of Double Operations are:");
        System.out.println("a + b * c = " + result1);
        System.out.println("a * b + c = " + result2);
        System.out.println("c + a / b = " + result3);
        System.out.println("a % b + c = " + result4);

        input.close();
    }
}
