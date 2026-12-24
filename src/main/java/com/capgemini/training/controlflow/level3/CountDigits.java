
package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

public class CountDigits {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        int count = 0;
        long temporaryNumber = Math.abs((long) number);

        if (temporaryNumber == 0) {
            count = 1;
        } else {

            while (temporaryNumber != 0) {
                temporaryNumber = temporaryNumber / 10;
                count++;
            }
        }

        System.out.println("The number of digits is: " + count);

        input.close();
    }
}
