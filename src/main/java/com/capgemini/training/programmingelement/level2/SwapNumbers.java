
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Creating a class to swap two numbers
public class SwapNumbers {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking the first number as user input
        System.out.print("Enter the first number: ");
        int number1 = input.nextInt();

        // Taking the second number as user input
        System.out.print("Enter the second number: ");
        int number2 = input.nextInt();

        // Displaying numbers before swapping
        System.out.println("Before swapping: " + number1
                + " and " + number2);

        // Swapping the numbers using a temporary variable
        int temporary = number1;
        number1 = number2;
        number2 = temporary;

        // Displaying swapped numbers
        System.out.println("The swapped numbers are "
                + number1 + " and " + number2);

        input.close();
    }
}
