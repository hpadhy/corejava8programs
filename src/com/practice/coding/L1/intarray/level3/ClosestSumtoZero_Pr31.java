package com.practice.coding.L1.intarray.level3;

import java.util.Arrays;

public class ClosestSumtoZero_Pr31 {
    public static void findClosestPair(int[] arr) {
        if (arr == null || arr.length < 2) {
            System.out.println("Array must contain at least two elements.");
            return;
        }

        // Sort the array
        Arrays.sort(arr);

        int left = 0;
        int right = arr.length - 1;
        int minSum = Integer.MAX_VALUE;
        int pairLeft = left, pairRight = right;

        while (left < right) {
            int sum = arr[left] + arr[right];

            // Update if this sum is closer to zero
            if (Math.abs(sum) < Math.abs(minSum)) {
                minSum = sum;
                pairLeft = left;
                pairRight = right;
            }

            // Move pointers based on sum
            if (sum < 0) {
                left++;
            } else {
                right--;
            }
        }

        System.out.printf("Pair with sum closest to zero: (%d, %d), Sum = %d%n",
                arr[pairLeft], arr[pairRight], minSum);
    }

    public static void main(String[] args) {
        int[] arr = {10, 60, -10, 70, -80, 85};

        System.out.println("Input array: " + Arrays.toString(arr));
    }
}