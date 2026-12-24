
package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

// Creating a class to check divisibility by 5
public class DivisibilityCheck {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking number as user input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Checking whether the number is divisible by 5
        if (number % 5 == 0) {
            System.out.println("Is the number " + number
                    + " divisible by 5? Yes");
        } else {
            System.out.println("Is the number " + number
                    + " divisible by 5? No");
        }

        input.close();
    }
}
