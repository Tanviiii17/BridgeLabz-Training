
package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

public class AbundantNumber {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number <= 0) {

            System.out.println("Please enter a positive integer.");

        } else {

            int sum = 0;

            for (int counter = 1; counter <= number / 2; counter++) {

                if (number % counter == 0) {
                    sum = sum + counter;
                }
            }

            if (sum > number) {
                System.out.println(number + " is an Abundant Number.");
            } else {
                System.out.println(number + " is not an Abundant Number.");
            }

            System.out.println("Sum of proper divisors: " + sum);
        }

        input.close();
    }
}
