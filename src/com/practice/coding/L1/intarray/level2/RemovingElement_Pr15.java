package com.practice.coding.L1.intarray.level2;

import java.util.Arrays;

public class RemovingElement_Pr15 {
    public static void main(String[] args) {
// Original array
        int[] numbers = {1, 2, 3, 4, 5, 6};

        // Example 1: Remove a specific value (e.g., remove all 3's)
        int valueToRemove = 3;
        int[] withoutValue = Arrays.stream(numbers)
                .filter(num -> num != valueToRemove)
                .toArray();

        System.out.println("Original array: " + Arrays.toString(numbers));
        System.out.println("After removing value " + valueToRemove + ": " + Arrays.toString(withoutValue));

        // Example 2: Remove element at a specific index (e.g., index 2)
        int indexToRemove = 2;
        if (indexToRemove >= 0 && indexToRemove < numbers.length) {
            int[] withoutIndex = Arrays.stream(numbers)
                    .filter(num -> num != numbers[indexToRemove] ||
                            indexToRemove != indexOf(numbers, num))
                    .toArray();
            System.out.println("After removing index " + indexToRemove + ": " + Arrays.toString(withoutIndex));
        } else {
            System.out.println("Invalid index: " + indexToRemove);
        }
    }

    // Helper method to find first occurrence index of a value
    private static int indexOf(int[] array, int value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                return i;
            }
        }
        return -1;
    }
}
