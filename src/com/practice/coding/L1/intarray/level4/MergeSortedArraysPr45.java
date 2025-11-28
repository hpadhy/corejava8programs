package com.practice.coding.L1.intarray.level4;

import java.util.Arrays;

public class MergeSortedArraysPr45{
    public static void main(String[] args) {
        // Example sorted arrays
        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8, 10};

        // Merge while maintaining sorted order
        int[] merged = mergeSortedArrays(arr1, arr2);

        // Output result
        System.out.println("Merged Sorted Array: " + Arrays.toString(merged));
    }

    /**
     * Merges two sorted arrays into one sorted array using Java 8 Streams.
     * @param arr1 First sorted array
     * @param arr2 Second sorted array
     * @return Merged sorted array
     */
    public static int[] mergeSortedArrays(int[] arr1, int[] arr2) {
        // Validate inputs
        if (arr1 == null) arr1 = new int[0];
        if (arr2 == null) arr2 = new int[0];

        return Arrays.stream(new int[][]{arr1, arr2}) // Stream of arrays
                .flatMapToInt(Arrays::stream)         // Flatten into IntStream
                .sorted()                             // Maintain sorted order
                .toArray();                           // Collect into array
    }
}
