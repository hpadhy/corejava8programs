package com.practice.coding_1;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class VowelConsonant {
    public static void main(String[] args) {


    List<String> words = Arrays.asList("apple", "banana", "cherry", "date");

    // Count vowels in each word
    Map<String, Long> vowelCounts = words.stream()
            .collect(Collectors.toMap(
                    word -> word, // Key: the word itself
                    word -> word.chars() // Convert to IntStream of characters
                            .mapToObj(c -> (char) c) // Convert int to char
                            .filter(c -> "aeiouAEIOU".indexOf(c) != -1) // Filter vowels
                            .count() // Count vowels
            ));

// Print the results
vowelCounts.forEach((word, count) ->
            System.out.println("Word: " + word + ", Vowel Count: " + count));
}
}
