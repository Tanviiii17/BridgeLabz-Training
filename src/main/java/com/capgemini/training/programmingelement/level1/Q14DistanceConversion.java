package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

class Q14DistanceConversion {

    public static void main(String[] args) {

        // Create Scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Take distance in feet
        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        // Convert feet into yards
        double yards = distanceInFeet / 3;

        // Convert feet into miles
        double miles = yards / 1760;

        // Display the results
        System.out.println("The distance in yards is " + yards +
                " and in miles is " + miles);

        input.close();
    }
}
