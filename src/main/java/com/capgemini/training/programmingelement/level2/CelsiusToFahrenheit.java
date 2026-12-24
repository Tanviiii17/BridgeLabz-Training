
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Creating a class to convert Celsius into Fahrenheit
public class CelsiusToFahrenheit {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking temperature in Celsius as user input
        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        // Converting Celsius into Fahrenheit
        double fahrenheitResult = (celsius * 9 / 5) + 32;

        // Displaying the converted temperature
        System.out.println("The " + celsius + " Celsius is "
                + fahrenheitResult + " Fahrenheit");

        input.close();
    }
}
