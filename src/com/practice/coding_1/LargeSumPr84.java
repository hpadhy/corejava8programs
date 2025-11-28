package com.practice.coding_1;

import java.math.BigInteger;
import java.util.Scanner;

public class LargeSumPr84 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Read first large number
            System.out.print("Enter first large number: ");
            String num1Str = scanner.nextLine().trim();

            // Read second large number
            System.out.print("Enter second large number: ");
            String num2Str = scanner.nextLine().trim();

            // Validate input (only digits and optional leading minus sign)
            if (!num1Str.matches("-?\\d+") || !num2Str.matches("-?\\d+")) {
                System.out.println("Invalid input. Please enter valid integers.");
                return;
            }

            // Convert to BigInteger
            BigInteger num1 = new BigInteger(num1Str);
            BigInteger num2 = new BigInteger(num2Str);

            // Calculate sum
            BigInteger sum = num1.add(num2);

            // Display result
            System.out.println("Sum: " + sum);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
    }
}}

