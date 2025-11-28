package com.practice.coding_2;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class CombinationPr85 {private static void generateCombinations(String prefix, String remaining, Set<String> results) {
    if (!prefix.isEmpty()) {
        results.add(prefix); // Add non-empty combination
    }
    for (int i = 0; i < remaining.length(); i++) {
        generateCombinations(prefix + remaining.charAt(i), remaining.substring(i + 1), results);
    }
}

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Input validation
        if (input == null || input.trim().isEmpty()) {
            System.out.println("Invalid input. Please enter a non-empty string.");
            return;
        }

        Set<String> combinations = new LinkedHashSet<>(); // Maintain insertion order & uniqueness
        generateCombinations("", input, combinations);

        System.out.println("All possible combinations:");
        combinations.forEach(System.out::println);

        scanner.close();
    }
}
