package com.practice.coding.L1.intarray.Level5;

import java.util.Arrays;

public class ProductOfOthersPr49 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        // Validate input
        if (arr == null || arr.length == 0) {
            System.out.println("Array is empty or null.");
            return;
        }

        int n = arr.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int[] result = new int[n];

        // Build prefix products
        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * arr[i - 1];
        }

        // Build suffix products
        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * arr[i + 1];
        }

        // Multiply prefix and suffix for result
        for (int i = 0; i < n; i++) {
            result[i] = prefix[i] * suffix[i];
        }

        // Output
        System.out.println("Original array: " + Arrays.toString(arr));
        System.out.println("Modified array: " + Arrays.toString(result));
    }
}
