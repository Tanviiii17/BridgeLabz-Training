
package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class CountdownWhile {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter countdown starting number: ");
        int counter = input.nextInt();

        if (counter < 1) {
            System.out.println("Please enter a positive number.");
        } else {
            while (counter >= 1) {
                System.out.println(counter);
                counter--;
            }

            System.out.println("Launch!");
        }

        input.close();
    }
}
