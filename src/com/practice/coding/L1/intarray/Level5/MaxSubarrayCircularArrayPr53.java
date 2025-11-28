package com.practice.coding.L1.intarray.Level5;

public class MaxSubarrayCircularArrayPr53 {
    public static int kadane(int[] arr) {
        int maxEndingHere = arr[0], maxSoFar = arr[0];
        for (int i = 1; i < arr.length; i++) {
            maxEndingHere = Math.max(arr[i], maxEndingHere + arr[i]);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }
        return maxSoFar;
    }

    public static int maxCircularSubarraySum(int[] arr) {
        int n = arr.length;

// Step 1: Find the maximum subarray sum using Kadane's algorithm
        int maxKadane = kadane(arr);

// Step 2: Find the total sum of the array and invert the elements
        int totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += arr[i];
            arr[i] = -arr[i]; // Invert the array elements
        }

// Step 3: Find the maximum subarray sum for the inverted array
        int maxInvertedKadane = kadane(arr);

// Step 4: Calculate the maximum circular sum
        int maxCircularSum = totalSum + maxInvertedKadane;

// Handle edge case where all elements are negative
        if (maxCircularSum == 0) {
            return maxKadane;
        }

        return Math.max(maxKadane, maxCircularSum);
    }

    public static void main(String[] args) {
        int[] arr = {8, -8, 9, -9, 10, -11, 12};
        System.out.println("Maximum Circular Subarray Sum: " + maxCircularSubarraySum(arr));
    }


}
