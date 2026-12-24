
package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

public class GradeCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Physics marks: ");
        double physics = input.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistry = input.nextDouble();

        System.out.print("Enter Mathematics marks: ");
        double mathematics = input.nextDouble();

        if (physics < 0 || physics > 100 ||
                chemistry < 0 || chemistry > 100 ||
                mathematics < 0 || mathematics > 100) {

            System.out.println("Invalid marks. Enter marks between 0 and 100.");

        } else {

            double totalMarks = physics + chemistry + mathematics;
            double averageMarks = totalMarks / 3;

            String grade;
            String remarks;

            if (averageMarks >= 90) {
                grade = "A";
                remarks = "Excellent";
            } else if (averageMarks >= 80) {
                grade = "B";
                remarks = "Very Good";
            } else if (averageMarks >= 70) {
                grade = "C";
                remarks = "Good";
            } else if (averageMarks >= 60) {
                grade = "D";
                remarks = "Average";
            } else if (averageMarks >= 50) {
                grade = "E";
                remarks = "Pass";
            } else {
                grade = "F";
                remarks = "Fail";
            }

            System.out.println("Average Marks: " + averageMarks);
            System.out.println("Grade: " + grade);
            System.out.println("Remarks: " + remarks);
        }

        input.close();
    }
}
