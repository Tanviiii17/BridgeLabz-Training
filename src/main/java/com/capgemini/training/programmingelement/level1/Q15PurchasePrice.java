package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

class Q15PurchasePrice {

    public static void main(String[] args) {

        // Create Scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Take unit price and quantity
        System.out.print("Enter unit price: ");
        double unitPrice = input.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();

        // Calculate total purchase price
        double totalPrice = unitPrice * quantity;

        // Display the result
        System.out.println("The total purchase price is INR " +
                totalPrice + " if the quantity is " + quantity +
                " and unit price is INR " + unitPrice);

        input.close();
    }
}
