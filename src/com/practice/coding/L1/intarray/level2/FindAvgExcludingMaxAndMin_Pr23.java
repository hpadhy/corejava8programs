package com.practice.coding.L1.intarray.level2;

import java.util.Arrays;
import java.util.OptionalDouble;

public class FindAvgExcludingMaxAndMin_Pr23 {
    public static void main(String[] args) {
        int[] numbers = {5, 1, 9, 3, 7, 9, 1}; // Example array

        OptionalDouble average = averageExcludingMinMax(numbers);

        if (average.isPresent()) {
            System.out.println("Average excluding min and max: " + average.getAsDouble());
        } else {
            System.out.println("Not enough elements to compute average.");
        }
    }

    public static OptionalDouble averageExcludingMinMax(int[] arr) {
        // Validate input
        if (arr == null || arr.length <= 2) {
            return OptionalDouble.empty(); // Not enough elements
        }

        // Find min and max
        int min = Arrays.stream(arr).min().getAsInt();
        int max = Arrays.stream(arr).max().getAsInt();

        // Filter out all min and max values, then compute average
        return Arrays.stream(arr)
                .filter(x -> x != min && x != max).average();
    }

}
