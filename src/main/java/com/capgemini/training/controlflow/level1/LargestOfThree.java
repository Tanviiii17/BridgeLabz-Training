
package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

// Creating a class to find the largest of three numbers
public class LargestOfThree {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking three numbers as user input
        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        // Checking whether the first number is largest
        if (number1 >= number2 && number1 >= number3) {
            System.out.println("Is the first number the largest? Yes");
        } else {
            System.out.println("Is the first number the largest? No");
        }

        // Checking whether the second number is largest
        if (number2 >= number1 && number2 >= number3) {
            System.out.println("Is the second number the largest? Yes");
        } else {
            System.out.println("Is the second number the largest? No");
        }

        // Checking whether the third number is largest
        if (number3 >= number1 && number3 >= number2) {
            System.out.println("Is the third number the largest? Yes");
        } else {
            System.out.println("Is the third number the largest? No");
        }

        input.close();
    }
}
