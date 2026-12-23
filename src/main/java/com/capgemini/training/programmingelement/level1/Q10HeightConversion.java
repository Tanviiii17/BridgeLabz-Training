package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

class Q10HeightConversion {

    public static void main(String[] args) {

        // Create Scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Take height in centimeters
        System.out.print("Enter your height in cm: ");
        double height = input.nextDouble();

        // Convert centimeters into total inches
        double totalInches = height / 2.54;

        // Calculate feet and remaining inches
        int feet = (int) (totalInches / 12);
        double inches = totalInches - (feet * 12);

        // Display the result
        System.out.println("Your Height in cm is " + height +
                " while in feet is " + feet +
                " and inches is " + inches);

        input.close();
    }
}
