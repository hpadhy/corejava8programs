package com.practice.coding_1;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class FirstNonRepeatedCharPr76 {
    public static void main(String[] args) {
    String input = "swiss";

    // Create a frequency map using Streams
    Map<Character, Long> charCountMap = input.chars()
            .mapToObj(c -> (char) c)
            .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()));

    // Find the first non-repeating character
    Optional<Character> result = charCountMap.entrySet()
            .stream()
            .filter(entry -> entry.getValue() == 1)
            .map(Map.Entry::getKey)
            .findFirst();
// Display the result
System.out.println(result.isPresent() ? "First non-repeating character: " + result.get() : "No non-repeating character found.");
    }
}