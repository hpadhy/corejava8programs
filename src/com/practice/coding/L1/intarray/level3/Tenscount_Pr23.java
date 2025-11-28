package com.practice.coding.L1.intarray.level3;

import java.util.Arrays;

public class Tenscount_Pr23 {
    public static void main(String[] args) {
        int[] numbers = {10, 5, 10, 2, 10, 7};

        // Count how many times 10 appears
        long count = Arrays.stream(numbers)
                .filter(n -> n == 10)
                .count();

        // Check if exactly 3 tens exist
        if (count == 3) {
            System.out.println("Array contains exactly three 10s.");
        } else {
            System.out.println("Array does NOT contain exactly three 10s.");
        }
    }
}
