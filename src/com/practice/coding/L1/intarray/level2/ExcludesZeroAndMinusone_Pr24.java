package com.practice.coding.L1.intarray.level2;

import java.util.Arrays;

public class ExcludesZeroAndMinusone_Pr24 {
    public static boolean excludesZeroAndMinusOne(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        // Java 8 Stream API to check
        return Arrays.stream(arr)
                .noneMatch(num -> num == 0 || num == -1);
    }

    public static void main(String[] args) {
        try {
            int[] arr1 = {2, 3, 5, 7};
            int[] arr2 = {1, 0, 5, 7};
            int[] arr3 = {-1, 4, 6};

            System.out.println("Array 1 excludes 0 and -1? " + excludesZeroAndMinusOne(arr1)); // true
            System.out.println("Array 2 excludes 0 and -1? " + excludesZeroAndMinusOne(arr2)); // false
            System.out.println("Array 3 excludes 0 and -1? " + excludesZeroAndMinusOne(arr3)); // false

        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}




