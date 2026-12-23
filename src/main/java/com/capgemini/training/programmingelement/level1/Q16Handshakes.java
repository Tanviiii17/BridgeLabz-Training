package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

class Q16Handshakes {

    public static void main(String[] args) {

        // Create Scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Take number of students
        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        // Calculate maximum number of handshakes
        int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        // Display the result
        System.out.println("The maximum number of handshakes among " +
                numberOfStudents + " students is " + handshakes);

        input.close();
    }
}
