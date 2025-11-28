package com.practice.coding_1;

import java.util.Scanner;

public class InsertStringExamplePr80 {
    public static String insertString(String original, String toInsert, int index) {
        if (original == null || toInsert == null) {
            throw new IllegalArgumentException("Strings cannot be null.");
        }
        if (index < 0 || index > original.length()) {
            throw new IllegalArgumentException("Index out of range: " + index);
        }

        // Use StringBuilder for efficient string manipulation
        StringBuilder sb = new StringBuilder(original);
        sb.insert(index, toInsert);
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Get original string
            System.out.print("Enter the original string: ");
            String original = scanner.nextLine();

            // Get string to insert
            System.out.print("Enter the string to insert: ");
            String toInsert = scanner.nextLine();

            // Get index
            System.out.print("Enter the index to insert at: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid index. Please enter an integer.");
                return;
            }
            int index = scanner.nextInt();

            // Perform insertion
            String result = insertString(original, toInsert, index);
            System.out.println("Result: " + result);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}