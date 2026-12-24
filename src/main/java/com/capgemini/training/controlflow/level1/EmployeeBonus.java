
package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class EmployeeBonus {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        if (salary < 0 || yearsOfService < 0) {
            System.out.println("Invalid input.");
        } else if (yearsOfService > 5) {

            double bonus = salary * 5 / 100;

            System.out.println("Employee bonus amount is INR " + bonus);

        } else {

            System.out.println("Employee bonus amount is INR 0");
        }

        input.close();
    }
}
