package com.capgemini.training.programmingelement.level1;
class Q6UniversityDiscount {

    public static void main(String[] args) {

        // Store the university fee
        double fee = 125000;

        // Store the discount percentage
        double discountPercent = 10;

        // Calculate the discount amount
        double discount = (fee * discountPercent) / 100;

        // Calculate the final fee after discount
        double discountedFee = fee - discount;

        // Display the results
        System.out.println("The discount amount is INR " + discount +
                " and final discounted fee is INR " + discountedFee);
    }
}
