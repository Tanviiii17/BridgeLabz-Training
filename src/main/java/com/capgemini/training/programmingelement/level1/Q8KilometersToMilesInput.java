package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

class Q8KilometersToMilesInput {

    public static void main(String[] args) {

        // Create Scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Take distance in kilometers
        System.out.print("Enter distance in kilometers: ");
        double km = input.nextDouble();

        // Convert kilometers into miles
        double miles = km / 1.6;

        // Display the result
        System.out.println("The total miles is " + miles +
                " for the given " + km + " km");

        input.close();
    }
}
