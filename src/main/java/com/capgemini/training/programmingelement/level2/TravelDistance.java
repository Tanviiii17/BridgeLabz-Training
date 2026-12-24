
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Creating a class to calculate total travel distance
public class TravelDistance {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking traveler's name
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        // Taking city details
        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter intermediate city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        // Taking travel distances in miles
        System.out.print("Enter distance from " + fromCity
                + " to " + viaCity + " in miles: ");
        double distanceFromToVia = input.nextDouble();

        System.out.print("Enter distance from " + viaCity
                + " to " + toCity + " in miles: ");
        double distanceViaToFinalCity = input.nextDouble();

        // Taking total travel time
        System.out.print("Enter total time taken in hours: ");
        double timeTaken = input.nextDouble();

        // Calculating total distance
        double totalDistance = distanceFromToVia
                + distanceViaToFinalCity;

        // Displaying the travel details
        System.out.println("\nTravel Details");
        System.out.println("Name: " + name);
        System.out.println("Route: " + fromCity + " to "
                + viaCity + " to " + toCity);
        System.out.println("Total Distance: "
                + totalDistance + " miles");
        System.out.println("Time Taken: " + timeTaken + " hours");

        input.close();
    }
}

