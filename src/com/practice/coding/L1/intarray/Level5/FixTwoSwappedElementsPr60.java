package com.practice.coding.L1.intarray.Level5;

import java.util.Arrays;

public class FixTwoSwappedElementsPr60 {
    public static void fixArray(int[] arr) {
        if (arr == null || arr.length < 2) {
            System.out.println("Array too small to fix.");
            return;
        }

        int n = arr.length;
        int first = -1, second = -1;

        // Step 1: Find first misplaced element from left
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                first = i;
                break;
            }
        }

        // Step 2: Find second misplaced element from right
        for (int i = n - 1; i > 0; i--) {
            if (arr[i] < arr[i - 1]) {
                second = i;
                break;
            }
        }

        // Step 3: Swap them if found
        if (first != -1 && second != -1) {
            int temp = arr[first];
            arr[first] = arr[second];
            arr[second] = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 6, 4, 5, 3, 7, 8}; // Example: only 6 and 3 are swapped

        System.out.println("Original array: " + Arrays.toString(arr));
        fixArray(arr);
        System.out.println("Fixed array:    " + Arrays.toString(arr));
    }
}