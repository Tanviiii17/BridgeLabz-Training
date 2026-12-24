
package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

// Creating a class to calculate sum of natural numbers
public class SumOfNaturalNumbers {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking number as user input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Checking whether the number is natural
        if (number >= 1) {

            // Calculating sum using formula
            long sum = (long) number * (number + 1) / 2;

            // Displaying the result
            System.out.println("The sum of " + number
                    + " natural numbers is " + sum);

        } else {
            System.out.println("The number " + number
                    + " is not a natural number.");
        }

        input.close();
    }
}
