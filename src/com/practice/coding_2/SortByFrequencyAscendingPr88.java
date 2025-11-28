package com.practice.coding_2;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class SortByFrequencyAscendingPr88 {public static String sortByFrequency(String input) {
    if (input == null) {
        throw new IllegalArgumentException("Input string cannot be null");
    }
    if (input.isEmpty()) {
        return ""; // Return empty string if input is empty
    }

    // Step 1: Count frequency of each character
    Map<Character, Long> frequencyMap = input.chars()
            .mapToObj(c -> (char) c)
            .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()));

    // Step 2: Sort characters by frequency (ascending), then alphabetically
    return frequencyMap.entrySet().stream()
            .sorted(Comparator
                    .comparingLong(Map.Entry<Character, Long>::getValue) // frequency ascending
                    .thenComparing(Map.Entry::getKey)) // alphabetical if same frequency
            .map(entry -> String.valueOf(entry.getKey()).repeat(entry.getValue().intValue()))
            .collect(Collectors.joining());
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        try {
            String sorted = sortByFrequency(input);
            System.out.println("Sorted by frequency (ascending): " + sorted);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
