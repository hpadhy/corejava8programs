package com.practice.coding_1;

import java.util.Scanner;

public class RemoveLeadingZerosPr83 {public static String removeLeadingZeros(String input) {
    if (input == null) {
        return null; // Handle null input
    }

    // Trim spaces first
    String trimmed = input.trim();

    // If string is empty after trimming, return as is
    if (trimmed.isEmpty()) {
        return trimmed;
    }

    // Remove leading zeros using regex
    String result = trimmed.replaceFirst("^0+(?!$)", "");

    return result;
}

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string with leading zeros: ");
        String input = scanner.nextLine();

        String output = removeLeadingZeros(input);

        System.out.println("After removing leading zeros: " + output);

        scanner.close();
    }
}


