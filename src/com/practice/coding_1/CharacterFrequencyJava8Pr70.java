package com.practice.coding_1;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharacterFrequencyJava8Pr70 {
    public static void main(String args[]){
    Scanner scanner = new Scanner(System.in);

    // Prompt user for input
        System.out.println("Enter a string: ");
    String input = scanner.nextLine();

    // Validate input
        if (input == null || input.isEmpty()) {
        System.out.println("Input string cannot be empty.");
        return;
    }

    // Compute frequency using Java 8 Streams
    Map<Character, Long> frequencyMap = input.chars() // IntStream of characters
            .mapToObj(c -> (char) c) // Convert int to Character
            .collect(Collectors.groupingBy(
                    Function.identity(), // Group by character
                    LinkedHashMap::new,  // Preserve insertion order
                    Collectors.counting() // Count occurrences
            ));

    // Display results
        System.out.println("Character frequencies:");
        frequencyMap.forEach((ch, count) ->
            System.out.println("'" + ch + "' : " + count)
            );

        scanner.close();
}
}


