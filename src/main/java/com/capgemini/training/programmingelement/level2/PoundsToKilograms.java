
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Creating a class to convert pounds into kilograms
public class PoundsToKilograms {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking weight in pounds as user input
        System.out.print("Enter weight in pounds: ");
        double weight = input.nextDouble();

        // Converting pounds into kilograms
        double weightInKilograms = weight / 2.2;

        // Displaying the result
        System.out.println("The weight of the person in pound is "
                + weight + " and in kg is " + weightInKilograms);

        input.close();
    }
}
