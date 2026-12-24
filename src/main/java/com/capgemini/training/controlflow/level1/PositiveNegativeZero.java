
package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

// Creating a class to identify positive, negative or zero
public class PositiveNegativeZero {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking number as user input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Checking whether the number is positive, negative or zero
        if (number > 0) {
            System.out.println("The number is positive.");
        } else if (number < 0) {
            System.out.println("The number is negative.");
        } else {
            System.out.println("The number is zero.");
        }

        input.close();
    }
}
