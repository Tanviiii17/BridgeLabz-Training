
package com.capgemini.training.controlflow.level3;

public class DayOfWeek {

    public static void main(String[] args) {

        if (args.length != 3) {
            System.out.println("Please provide month, day and year.");
            return;
        }

        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        int year = Integer.parseInt(args[2]);

        if (year < 1582 || month < 1 || month > 12 || day < 1) {
            System.out.println("Invalid date.");
            return;
        }

        int[] daysInMonth = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        boolean isLeapYear = (year % 400 == 0)
                || (year % 4 == 0 && year % 100 != 0);

        if (isLeapYear) {
            daysInMonth[1] = 29;
        }

        if (day > daysInMonth[month - 1]) {
            System.out.println("Invalid date.");
            return;
        }

        int adjustedYear = year - (14 - month) / 12;

        int x = adjustedYear + adjustedYear / 4
                - adjustedYear / 100 + adjustedYear / 400;

        int adjustedMonth = month + 12 * ((14 - month) / 12) - 2;

        int dayOfWeek = (day + x + (31 * adjustedMonth) / 12) % 7;

        String[] weekDays = {
            "Sunday", "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday"
        };

        System.out.println("Day of the week: " + weekDays[dayOfWeek]);
        System.out.println("Day number: " + dayOfWeek);
    }
}
