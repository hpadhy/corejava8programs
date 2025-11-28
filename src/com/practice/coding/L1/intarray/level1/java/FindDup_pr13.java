package com.practice.coding.L1.intarray.level1.java;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDup_pr13 {
    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3, 4, 2, 7, 8, 1, 3, 5, 5};

        // Validate input
        if (numbers == null || numbers.length == 0) {
            System.out.println("Array is empty or null.");
            return;
        }

        // Find duplicates using Java 8 Streams
        Set<Integer> duplicates = Arrays.stream(numbers)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())) // Count occurrences
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 1) // Keep only elements with count > 1
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet()); // Store in a Set to avoid repetition

        if (duplicates.isEmpty()) {
            System.out.println("No duplicates found.");
        } else {
            System.out.println("Duplicate elements: " + duplicates);
        }
    }
}
