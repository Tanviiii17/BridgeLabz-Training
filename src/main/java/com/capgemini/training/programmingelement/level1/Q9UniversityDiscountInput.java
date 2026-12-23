package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

class Q9UniversityDiscountInput {

    public static void main(String[] args) {

        // Create Scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Take university fee as input
        System.out.print("Enter the university fee: ");
        double fee = input.nextDouble();

        // Take discount percentage as input
        System.out.print("Enter discount percentage: ");
        double discountPercent = input.nextDouble();

        // Calculate discount amount
        double discount = (fee * discountPercent) / 100;

        // Calculate final fee
        double discountedFee = fee - discount;

        // Display the results
        System.out.println("The discount amount is INR " + discount +
                " and final discounted fee is INR " + discountedFee);

        input.close();
    }
}
