
package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

// Creating a class to check whether the first number is smallest
public class SmallestOfThree {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking three numbers as user input
        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        // Checking whether the first number is smallest
        if (number1 <= number2 && number1 <= number3) {
            System.out.println("Is the first number the smallest? Yes");
        } else {
            System.out.println("Is the first number the smallest? No");
        }

        input.close();
    }
}
