
package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class MultiplicationTable {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        for (int counter = 6; counter <= 9; counter++) {

            int result = number * counter;

            System.out.println(number + " * " + counter
                    + " = " + result);
        }

        input.close();
    }
}
