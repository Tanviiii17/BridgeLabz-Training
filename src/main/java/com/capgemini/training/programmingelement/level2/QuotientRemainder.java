
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Creating a class to calculate quotient and remainder
public class QuotientRemainder {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking two numbers as user input
        System.out.print("Enter the first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter the second number: ");
        int number2 = input.nextInt();

        // Checking whether the second number is zero
        if (number2 == 0) {
            System.out.println("Division by zero is not possible.");
        } else {

            // Calculating quotient and remainder
            int quotient = number1 / number2;
            int remainder = number1 % number2;

            // Displaying the result
            System.out.println("The Quotient is " + quotient
                    + " and Remainder is " + remainder
                    + " of two numbers " + number1
                    + " and " + number2);
        }

        input.close();
    }
}
