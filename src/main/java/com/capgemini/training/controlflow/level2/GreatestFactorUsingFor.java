
package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class GreatestFactorUsingFor {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer greater than 1: ");
        int number = input.nextInt();

        if (number <= 1) {

            System.out.println("Please enter an integer greater than 1.");

        } else {

            int greatestFactor = 1;

            for (int counter = number - 1; counter >= 1; counter--) {

                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
            }

            System.out.println("The greatest factor of "
                    + number + " beside itself is " + greatestFactor);
        }

        input.close();
    }
}
