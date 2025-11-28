package com.practice.coding.L1.intarray.Level5;

import java.util.Arrays;
import java.util.Scanner;

public class SmallestSubarrayToSortPr58 {
    public static int[] findUnsortedSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 1) return new int[]{-1, -1}; // Already sorted if size <= 1

        int start = -1, end = -1;

        // Step 1: Find the first element from the left that is out of order
        for (int i = 0; i < n - 1; i++) {
            if (nums[i] > nums[i + 1]) {
                start = i;
                break;
            }
        }

        // If no such element found, array is already sorted
        if (start == -1) return new int[]{-1, -1};

        // Step 2: Find the first element from the right that is out of order
        for (int i = n - 1; i > 0; i--) {
            if (nums[i] < nums[i - 1]) {
                end = i;
                break;
            }
        }

        // Step 3: Find min and max in the identified subarray
        int subMin = Arrays.stream(nums, start, end + 1).min().getAsInt();
        int subMax = Arrays.stream(nums, start, end + 1).max().getAsInt();

        // Step 4: Expand start to the left if needed
        while (start > 0 && nums[start - 1] > subMin) {
            start--;
        }

        // Step 5: Expand end to the right if needed
        while (end < n - 1 && nums[end + 1] < subMax) {
            end++;
        }

        return new int[]{start, end};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter array elements (space-separated): ");
            String[] input = sc.nextLine().trim().split("\\s+");
            int[] nums = Arrays.stream(input)
                    .mapToInt(Integer::parseInt)
                    .toArray();

            int[] result = findUnsortedSubarray(nums);

            if (result[0] == -1) {
                System.out.println("The array is already sorted.");
            } else {
                System.out.printf("Sort subarray from index %d to %d: %s%n",
                        result[0], result[1],
                        Arrays.toString(Arrays.copyOfRange(nums, result[0], result[1] + 1)));
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }

    }
}