package org.example;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome To Ounce Concersion!");
        System.out.println("");
        try {
            // Prompt user for input
            System.out.print("How many ounces do you have? : ");
            
            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a numeric value.");
                return;
            }

            double totalOunces = scanner.nextDouble();

            // Handle negative input
            if (totalOunces < 0) {
                System.out.println("Ounces cannot be negative.");
                return;
            }

            // Conversion constants
            final double toPounds = 16.0;

            // Calculate pounds and remaining ounces
            int pounds = (int) (totalOunces / toPounds);
            double remainingOunces = totalOunces % toPounds;

            // Calculate decimal pounds
            double decimalPounds = totalOunces / toPounds;

            // Output results
            System.out.println("Thank you! Currently converting your entry.");
            System.out.println("");
            System.out.printf("Entry total is equivalent to %d lb and %.2f oz%n", pounds, remainingOunces);
            System.out.printf("Entry total is equivalent to %.4f lbs%n", decimalPounds);

        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
