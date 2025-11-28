package com.practice.coding.L1.intarray.Level6;

import java.util.Arrays;
import java.util.Scanner;

public class MissingLetterFinderpR63 {
    // Method to find the missing letter
    public static Character findMissingLetter(char[] letters) {
        if (letters == null || letters.length < 2) {
            throw new IllegalArgumentException("Array must have at least 2 letters.");
        }

        for (int i = 0; i < letters.length - 1; i++) {
            // Check if the next letter is not exactly 1 greater in ASCII value
            if (letters[i + 1] - letters[i] != 1) {
                return (char) (letters[i] + 1);
            }
        }
        return null; // No missing letter found
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter consecutive letters (e.g., a b c e): ");
            String inputLine = sc.nextLine().trim();

            if (inputLine.isEmpty()) {
                System.out.println("No input provided.");
                return;
            }

            // Split and validate input
            String[] parts = inputLine.split("\\s+");
            char[] letters = new char[parts.length];
            for (int i = 0; i < parts.length; i++) {
                if (parts[i].length() != 1 || !Character.isLetter(parts[i].charAt(0))) {
                    System.out.println("Invalid input: only single letters allowed.");
                    return;
                }
                letters[i] = parts[i].charAt(0);
            }

            Character missing = findMissingLetter(letters);
            if (missing != null) {
                System.out.println("Missing letter: " + missing);
            } else {
                System.out.println("No missing letter found.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}