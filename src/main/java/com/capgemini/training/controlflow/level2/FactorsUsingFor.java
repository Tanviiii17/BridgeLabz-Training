
package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class FactorsUsingFor {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number <= 0) {

            System.out.println("Please enter a positive integer.");

        } else {

            System.out.println("Factors of " + number + " are:");

            for (int counter = 1; counter <= number; counter++) {

                if (number % counter == 0) {
                    System.out.println(counter);
                }
            }
        }

        input.close();
    }
}
