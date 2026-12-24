
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Creating a class to distribute chocolates among children
public class ChocolateDistribution {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking number of chocolates
        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = input.nextInt();

        // Taking number of children
        System.out.print("Enter number of children: ");
        int numberOfChildren = input.nextInt();

        // Checking whether the number of children is valid
        if (numberOfChildren <= 0) {

            System.out.println("Number of children must be greater than zero.");

        } else if (numberOfChocolates < 0) {

            System.out.println("Number of chocolates cannot be negative.");

        } else {

            // Calculating chocolates each child gets
            int chocolatesPerChild =
                    numberOfChocolates / numberOfChildren;

            // Calculating remaining chocolates
            int remainingChocolates =
                    numberOfChocolates % numberOfChildren;

            // Displaying the result
            System.out.println("The number of chocolates each child gets is "
                    + chocolatesPerChild
                    + " and the number of remaining chocolates are "
                    + remainingChocolates);
        }

        input.close();
    }
}
