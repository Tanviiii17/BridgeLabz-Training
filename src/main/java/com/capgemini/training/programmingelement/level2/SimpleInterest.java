
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Creating a class to calculate simple interest
public class SimpleInterest {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking principal amount as user input
        System.out.print("Enter principal amount: ");
        double principal = input.nextDouble();

        // Taking rate of interest as user input
        System.out.print("Enter rate of interest: ");
        double rate = input.nextDouble();

        // Taking time as user input
        System.out.print("Enter time in years: ");
        double time = input.nextDouble();

        // Calculating simple interest
        double simpleInterest = (principal * rate * time) / 100;

        // Displaying the result
        System.out.println("The Simple Interest is "
                + simpleInterest
                + " for Principal " + principal
                + ", Rate of Interest " + rate
                + " and Time " + time);

        input.close();
    }
}
