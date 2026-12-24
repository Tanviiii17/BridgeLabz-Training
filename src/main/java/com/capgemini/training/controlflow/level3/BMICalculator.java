
package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

public class BMICalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in kilograms: ");
        double weight = input.nextDouble();

        System.out.print("Enter height in centimeters: ");
        double heightInCm = input.nextDouble();

        if (weight <= 0 || heightInCm <= 0) {

            System.out.println("Please enter valid weight and height.");

        } else {

            double heightInMeters = heightInCm / 100;
            double bmi = weight / (heightInMeters * heightInMeters);

            System.out.println("Your BMI is: " + bmi);

            if (bmi < 18.5) {
                System.out.println("Weight Status: Underweight");
            } else if (bmi < 25) {
                System.out.println("Weight Status: Normal weight");
            } else if (bmi < 30) {
                System.out.println("Weight Status: Overweight");
            } else {
                System.out.println("Weight Status: Obese");
            }
        }

        input.close();
    }
}
