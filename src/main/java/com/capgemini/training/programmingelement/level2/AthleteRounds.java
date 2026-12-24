
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Creating a class to calculate the number of rounds
public class AthleteRounds {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking three sides of the triangular track
        System.out.print("Enter first side in meters: ");
        double side1 = input.nextDouble();

        System.out.print("Enter second side in meters: ");
        double side2 = input.nextDouble();

        System.out.print("Enter third side in meters: ");
        double side3 = input.nextDouble();

        // Calculating perimeter of the triangular track
        double perimeter = side1 + side2 + side3;

        // Required distance is 5 kilometers
        double requiredDistance = 5000;

        // Calculating number of rounds
        int numberOfRounds = (int) Math.ceil(
                requiredDistance / perimeter);

        // Displaying the result
        System.out.println("The total number of rounds the athlete "
                + "will run is " + numberOfRounds
                + " to complete 5 km");

        input.close();
    }
}
