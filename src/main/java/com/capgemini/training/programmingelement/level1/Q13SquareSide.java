package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

class Q13SquareSide {

    public static void main(String[] args) {

        // Create Scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Take perimeter as input
        System.out.print("Enter perimeter of square: ");
        double perimeter = input.nextDouble();

        // Calculate the side of square
        double side = perimeter / 4;

        // Display the result
        System.out.println("The length of the side is " + side +
                " whose perimeter is " + perimeter);

        input.close();
    }
}
