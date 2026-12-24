
package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class FactorsUsingWhile {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number <= 0) {

            System.out.println("Please enter a positive integer.");

        } else {

            int counter = 1;

            System.out.println("Factors of " + number + " are:");

            while (counter <= number) {

                if (number % counter == 0) {
                    System.out.println(counter);
                }

                counter++;
            }
        }

        input.close();
    }
}
