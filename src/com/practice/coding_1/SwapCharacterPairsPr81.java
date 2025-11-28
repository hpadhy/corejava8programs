package com.practice.coding_1;

import java.util.Scanner;

public class SwapCharacterPairsPr81 {
    public static String swapPairs(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }

        char[] chars = input.toCharArray();
        for (int i = 0; i < chars.length - 1; i += 2) {
            // Swap adjacent characters
            char temp = chars[i];
            chars[i] = chars[i + 1];
            chars[i + 1] = temp;
        }
        return new String(chars);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        // Validate empty input
        if (input.trim().isEmpty()) {
            System.out.println("Empty string provided. Nothing to swap.");
        } else {
            String swapped = swapPairs(input);
            System.out.println("Swapped string: " + swapped);
        }

        sc.close();

    }}
