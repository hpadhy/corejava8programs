package com.practice.coding_1;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class EvenOddLengthWordsPr77 {
    public static void main(String[] args) {
        String[] wordsArray = {"Java", "Stream", "API", "Lambda", "Code", "is", "fun", null, ""};

        // Convert array to list for easier processing
        List<String> words = Arrays.asList(wordsArray);

        // Filter out null or empty strings
        List<String> validWords = words.stream()
                .filter(Objects::nonNull)       // remove nulls
                .filter(w -> !w.trim().isEmpty()) // remove empty/blank strings
                .collect(Collectors.toList());

        // Even length words
        List<String> evenLengthWords = validWords.stream()
                .filter(w -> w.length() % 2 == 0)
                .collect(Collectors.toList());

        // Odd length words
        List<String> oddLengthWords = validWords.stream()
                .filter(w -> w.length() % 2 != 0)
                .collect(Collectors.toList());

        // Output results
        System.out.println("Even length words: " + evenLengthWords);
        System.out.println("Odd length words: " + oddLengthWords);

    }
}
