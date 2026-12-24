
package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class PowerUsingWhile {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the base number: ");
        int number = input.nextInt();

        System.out.print("Enter the power: ");
        int power = input.nextInt();

        if (number < 0 || power < 0) {

            System.out.println("Please enter non-negative integers.");

        } else {

            long result = 1;
            int counter = 0;

            while (counter < power) {
                result = result * number;
                counter++;
            }

            System.out.println(number + " raised to the power "
                    + power + " is " + result);
        }

        input.close();
    }
}
