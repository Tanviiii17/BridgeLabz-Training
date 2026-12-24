
package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

// Creating a class to check voting eligibility
public class VotingEligibility {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking age as user input
        System.out.print("Enter your age: ");
        int age = input.nextInt();

        // Checking voting eligibility
        if (age >= 18) {
            System.out.println("The person's age is " + age
                    + " and can vote.");
        } else if (age >= 0) {
            System.out.println("The person's age is " + age
                    + " and cannot vote.");
        } else {
            System.out.println("Invalid age entered.");
        }

        input.close();
    }
}
