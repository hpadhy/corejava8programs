package com.practice.coding.L1.intarray.Level6;

import java.util.Arrays;

public class MissingLetterFinderpR63 {
    public static char findMissingLetter(char[] letters) {
        // Validate input
        if (letters == null || letters.length < 2) {
            throw new IllegalArgumentException("Array must contain at least two letters.");
        }

        // Ensure all are letters
        if (!Arrays.stream(letters).allMatch(Character:: isLetter)) {
            throw new IllegalArgumentException("Array must contain only letters.");
        }

        // Iterate and find the missing letter
        for (int i = 0; i < letters.length - 1; i++) {
            if (letters[i + 1] - letters[i] != 1) {
                return (char) (letters[i] + 1);
            }
        }

        throw new IllegalArgumentException("No missing letter found in the sequence.");
    }

    public static void main(String[] args) {
        // Example test cases
        char[] seq1 = {'a', 'b', 'c', 'e'};
        char[] seq2 = {'O', 'P', 'Q', 'S'};

        try {
            System.out.println("Missing letter in seq1: " + findMissingLetter(seq1)); // Output: d
            System.out.println("Missing letter in seq2: " + findMissingLetter(seq2)); // Output: R
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}