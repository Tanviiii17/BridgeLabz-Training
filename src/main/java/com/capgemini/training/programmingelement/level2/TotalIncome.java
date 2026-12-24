
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Creating a class to calculate total income
public class TotalIncome {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking salary as user input
        System.out.print("Enter your salary: ");
        double salary = input.nextDouble();

        // Taking bonus as user input
        System.out.print("Enter your bonus: ");
        double bonus = input.nextDouble();

        // Calculating total income
        double totalIncome = salary + bonus;

        // Displaying the result
        System.out.println("The salary is INR " + salary
                + " and bonus is INR " + bonus
                + ". Hence Total Income is INR " + totalIncome);

        input.close();
    }
}
