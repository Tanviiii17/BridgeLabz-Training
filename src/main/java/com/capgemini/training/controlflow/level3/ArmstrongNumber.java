
package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

public class ArmstrongNumber {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number < 0) {

            System.out.println("Please enter a non-negative integer.");

        } else {

            int originalNumber = number;
            int temporaryNumber = number;
            int sum = 0;
            int numberOfDigits = 0;

            if (temporaryNumber == 0) {
                numberOfDigits = 1;
            }

            while (temporaryNumber != 0) {
                numberOfDigits++;
                temporaryNumber = temporaryNumber / 10;
            }

            temporaryNumber = number;

            while (temporaryNumber != 0) {

                int digit = temporaryNumber % 10;
                int digitPower = 1;

                for (int counter = 1; counter <= numberOfDigits; counter++) {
                    digitPower = digitPower * digit;
                }

                sum = sum + digitPower;
                temporaryNumber = temporaryNumber / 10;
            }

            if (originalNumber == sum) {
                System.out.println(originalNumber + " is an Armstrong Number.");
            } else {
                System.out.println(originalNumber + " is not an Armstrong Number.");
            }
        }

        input.close();
    }
}
