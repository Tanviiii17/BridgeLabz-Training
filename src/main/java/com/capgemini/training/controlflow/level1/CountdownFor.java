
package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class CountdownFor {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter countdown starting number: ");
        int counter = input.nextInt();

        if (counter < 1) {
            System.out.println("Please enter a positive number.");
        } else {
            for (int number = counter; number >= 1; number--) {
                System.out.println(number);
            }

            System.out.println("Launch!");
        }

        input.close();
    }
}
