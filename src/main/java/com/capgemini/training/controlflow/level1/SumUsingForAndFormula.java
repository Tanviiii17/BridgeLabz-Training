
package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class SumUsingForAndFormula {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number < 1) {
            System.out.println("The number is not a natural number.");
        } else {

            long formulaSum = (long) number * (number + 1) / 2;

            long forSum = 0;

            for (int counter = 1; counter <= number; counter++) {
                forSum = forSum + counter;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + forSum);

            if (formulaSum == forSum) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Both results are not equal.");
            }
        }

        input.close();
    }
}
