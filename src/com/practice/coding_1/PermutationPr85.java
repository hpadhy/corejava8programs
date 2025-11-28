package com.practice.coding_1;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.practice.coding.L1.intarray.Level5.GenerateAllPermutationPr54.permute;

public class PermutationPr85 {
    private static Stream<String> permutations(String prefix, String remaining) {
        if (remaining.isEmpty()) {
            return Stream.of(prefix); // Base case: one complete permutation
        }
        return Stream.iterate(0, i -> i + 1)
                .limit(remaining.length())
                .flatMap(i -> permutations(
                        prefix + remaining.charAt(i),
                        remaining.substring(0, i) + remaining.substring(i + 1)
                ));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("Empty string has no permutations.");
            return;
        }

        // Generate permutations and remove duplicates
        Set<String> result = permutations("", input)
                .collect(Collectors.toCollection(LinkedHashSet::new));

        // Print results
        System.out.println("Total permutations: " + result.size());
        result.forEach(System.out::println);

    }
}