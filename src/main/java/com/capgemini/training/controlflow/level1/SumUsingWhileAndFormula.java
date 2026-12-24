
package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class SumUsingWhileAndFormula {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number < 1) {
            System.out.println("The number is not a natural number.");
        } else {

            long formulaSum = (long) number * (number + 1) / 2;

            long whileSum = 0;
            int counter = 1;

            while (counter <= number) {
                whileSum = whileSum + counter;
                counter++;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + whileSum);

            if (formulaSum == whileSum) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Both results are not equal.");
            }
        }

        input.close();
    }
}
