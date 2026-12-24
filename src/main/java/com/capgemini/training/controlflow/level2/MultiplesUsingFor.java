
package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class MultiplesUsingFor {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer less than 100: ");
        int number = input.nextInt();

        if (number <= 0 || number >= 100) {

            System.out.println("Please enter a positive integer below 100.");

        } else {

            System.out.println("Multiples of " + number + " below 100:");

            for (int counter = 100; counter >= 1; counter--) {

                if (counter % number == 0) {
                    System.out.println(counter);
                    continue;
                }
            }
        }

        input.close();
    }
}
