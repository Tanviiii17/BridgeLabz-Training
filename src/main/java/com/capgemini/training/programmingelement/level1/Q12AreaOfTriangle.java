package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

class Q12AreaOfTriangle {

    public static void main(String[] args) {

        // Create Scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Take base and height as input in inches
        System.out.print("Enter base in inches: ");
        double base = input.nextDouble();

        System.out.print("Enter height in inches: ");
        double height = input.nextDouble();

        // Calculate area in square inches
        double areaInches = 0.5 * base * height;

        // Convert square inches into square centimeters
        double areaCm = areaInches * 6.4516;

        // Display the results
        System.out.println("The area of triangle in square inches is " +
                areaInches + " and in square centimeters is " + areaCm);

        input.close();
    }
}
