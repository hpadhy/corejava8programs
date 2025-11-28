package com.practice.coding.L1.intarray.Level5;

import java.util.Arrays;
import java.util.Scanner;

public class MinSubarraySum {
    public static int minSubarraySum(int[] arr, int k) {
        if (arr == null || arr.length < k || k <= 0) {
            throw new IllegalArgumentException("Invalid array or subarray size.");
        }

        // Compute sum of first window
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        int minSum = windowSum;

        // Slide the window
        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i] - arr[i - k]; // Add new element, remove old
            minSum = Math.min(minSum, windowSum);
        }

        return minSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input array
            System.out.print("Enter array elements (space-separated): ");
            int[] arr = Arrays.stream(sc.nextLine().trim().split("\\s+"))
                    .mapToInt(Integer::parseInt)
                    .toArray();

            // Input subarray size
            System.out.print("Enter subarray size (k): ");
            int k = sc.nextInt();

            int result = minSubarraySum(arr, k);
            System.out.println("Minimum subarray sum of size " + k + " is: " + result);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter integers only.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            sc.close();
        }
    }
}
