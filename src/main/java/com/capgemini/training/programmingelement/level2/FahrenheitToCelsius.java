
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Creating a class to convert Fahrenheit into Celsius
public class FahrenheitToCelsius {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking temperature in Fahrenheit as user input
        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        // Converting Fahrenheit into Celsius
        double celsiusResult = (fahrenheit - 32) * 5 / 9;

        // Displaying the converted temperature
        System.out.println("The " + fahrenheit + " Fahrenheit is "
                + celsiusResult + " Celsius");

        input.close();
    }
}
