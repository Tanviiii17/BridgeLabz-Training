package com.capgemini.training.programmingelement.level1;
class Q5PensDistribution {

    public static void main(String[] args) {

        // Store total number of pens and students
        int pens = 14;
        int students = 3;

        // Calculate pens received by each student
        int pensPerStudent = pens / students;

        // Calculate remaining pens
        int remainingPens = pens % students;

        // Display the results
        System.out.println("The Pen Per Student is " + pensPerStudent +
                " and the remaining pen not distributed is " + remainingPens);
    }
}
