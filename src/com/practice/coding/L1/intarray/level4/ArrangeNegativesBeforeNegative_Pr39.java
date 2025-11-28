package com.practice.coding.L1.intarray.level4;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ArrangeNegativesBeforeNegative_Pr39 {
    public static void main(String[] args) {
        int[] arr = {3, -2, 5, -7, 1, -4, 0};

        // Separate positives (including zero) and negatives, then merge
        int[] result = Arrays.stream(arr)
                .boxed() // Convert to Integer for filtering
                .sorted((a, b) -> {
                    if (a >= 0 && b < 0) return -1; // positives first
                    if (a < 0 && b >= 0) return 1;  // negatives later
                    return 0; // keep relative order for same sign
                })
                .mapToInt(Integer::intValue)
                .toArray();

        System.out.println("Original: " + Arrays.toString(arr));
        System.out.println("Rearranged: " + Arrays.toString(result));
    }





}
