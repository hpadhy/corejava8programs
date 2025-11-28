package com.practice.coding.L1.intarray.level4;

import java.util.*;

public class ZeroSumSubarraysPr44 {
    public static void printZeroSumSubarrays(int[] arr) {
        // Map to store cumulative sum and list of indices where it occurs
        Map<Integer, List<Integer>> sumMap = new HashMap<>();
        int sum = 0;

        // Initialize with sum 0 at index -1 to handle subarrays starting from index 0
        sumMap.put(0, new ArrayList<>(Arrays.asList(-1)));

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            // If sum already exists, we found subarrays with zero sum
            if (sumMap.containsKey(sum)) {
                for (int startIndex : sumMap.get(sum)) {
                    // Print subarray from startIndex+1 to i
                    System.out.println(Arrays.toString(Arrays.copyOfRange(arr, startIndex + 1, i + 1)));
                }
            }

            // Add current index to the list for this sum
            sumMap.computeIfAbsent(sum, k -> new ArrayList<>()).add(i);
        }
    }

    public static void main(String[] args) {
        int[] arr = {3, 4, -7, 1, 3, -4, -2, -2};

        System.out.println("Subarrays with sum 0:");
        printZeroSumSubarrays(arr);
    }
}