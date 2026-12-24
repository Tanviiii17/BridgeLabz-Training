
package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class OddEvenNumbers {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number < 1) {
            System.out.println("Please enter a natural number.");
        } else {

            for (int counter = 1; counter <= number; counter++) {

                if (counter % 2 == 0) {
                    System.out.println(counter + " is an even number.");
                } else {
                    System.out.println(counter + " is an odd number.");
                }
            }
        }

        input.close();
    }
}
