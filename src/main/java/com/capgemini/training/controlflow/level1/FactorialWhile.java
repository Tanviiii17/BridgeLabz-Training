
package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class FactorialWhile {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {

            long factorial = 1;
            int counter = 1;

            while (counter <= number) {
                factorial = factorial * counter;
                counter++;
            }

            System.out.println("Factorial of " + number
                    + " is " + factorial);
        }

        input.close();
    }
}
