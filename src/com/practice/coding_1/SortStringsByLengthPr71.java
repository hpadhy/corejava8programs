package com.practice.coding_1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortStringsByLengthPr71 {
    public static void main(String[] args) {
        List<String> strings = Arrays.asList("apple", "banana", "kiwi", "grape", "pineapple");

// Sort the list by string length in ascending order
        strings.sort(Comparator.comparingInt(String::length));

// Print the sorted list
        System.out.println("Sorted by length (ascending): " + strings);

// Sort the list by string length in descending order
        strings.sort(Comparator.comparingInt(String::length).reversed());

// Print the sorted list
        System.out.println("Sorted by length (descending): " + strings);
    }
}