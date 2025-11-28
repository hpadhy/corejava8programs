package com.practice.coding.L1.intarray.Level5;

import java.util.Arrays;
import java.util.OptionalInt;

public class MaxDifferencePr51 {public static void main(String[] args) {
    int[] arr = {2, 9, 1, 15, 7, -3, 20};

    // Validate input
    if (arr == null || arr.length < 2) {
        System.out.println("Array must contain at least two elements.");
        return;
    }

    // Find min and max using Java 8 Streams
    OptionalInt minOpt = Arrays.stream(arr).min();
    OptionalInt maxOpt = Arrays.stream(arr).max();

    if (minOpt.isPresent() && maxOpt.isPresent()) {
        int min = minOpt.getAsInt();
        int max = maxOpt.getAsInt();
        int maxDiff = max - min;

        System.out.println("Minimum element: " + min);
        System.out.println("Maximum element: " + max);
        System.out.println("Maximum difference: " + maxDiff);
    } else {
        System.out.println("Unable to compute difference.");
    }
}
}
