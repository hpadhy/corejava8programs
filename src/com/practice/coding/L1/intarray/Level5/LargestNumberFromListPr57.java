package com.practice.coding.L1.intarray.Level5;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class LargestNumberFromListPr57 {
    public static String formLargestNumber(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return "0"; // Handle empty list
        }

        // Convert integers to strings for custom sorting
        String result = numbers.stream()
                .map(String::valueOf)
                // Sort based on which concatenation gives a larger number
                .sorted((a, b) -> (b + a).compareTo(a + b))
                .collect(Collectors.joining());

        // Remove leading zeros (e.g., [0,0] -> "0")
        String cleaned = result.replaceFirst("^0+(?!$)", "");
        return cleaned;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter numbers separated by spaces: ");
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("No numbers entered.");
                return;
            }

            // Parse input into a list of non-negative integers
            List<Integer> numbers = Arrays.stream(input.split("\\s+"))
                    .map(Integer::parseInt)
                    .filter(n -> n >= 0) // Ensure non-negative
                    .collect(Collectors.toList());

            String largestNumber = formLargestNumber(numbers);
            System.out.println("Largest formed number: " + largestNumber);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter only non-negative integers.");
        } finally {
            sc.close();

        }
    }}