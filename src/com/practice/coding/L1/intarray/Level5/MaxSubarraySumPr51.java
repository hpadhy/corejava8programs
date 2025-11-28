package com.practice.coding.L1.intarray.Level5;

import java.util.Arrays;
import java.util.Scanner;

public class MaxSubarraySumPr51 {
    public static Result findMaxSubarray(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }

        int maxSoFar = nums[0];
        int maxEndingHere = nums[0];
        int start = 0, end = 0, tempStart = 0;

        for (int i = 1; i < nums.length; i++) {
            // If current element is greater than sum till now, start new subarray
            if (nums[i] > maxEndingHere + nums[i]) {
                maxEndingHere = nums[i];
                tempStart = i;
            } else {
                maxEndingHere += nums[i];
            }

            // Update maxSoFar if needed
            if (maxEndingHere > maxSoFar) {
                maxSoFar = maxEndingHere;
                start = tempStart;
                end = i;
            }
        }

        return new Result(maxSoFar, start, end, Arrays.copyOfRange(nums, start, end + 1));
    }

    // Helper class to store result
    public static class Result {
        int maxSum;
        int startIndex;
        int endIndex;
        int[] subarray;

        Result(int maxSum, int startIndex, int endIndex, int[] subarray) {
            this.maxSum = maxSum;
            this.startIndex = startIndex;
            this.endIndex = endIndex;
            this.subarray = subarray;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter array elements (space-separated): ");
            int[] nums = Arrays.stream(sc.nextLine().trim().split("\\s+"))
                    .mapToInt(Integer::parseInt)
                    .toArray();

            Result res = findMaxSubarray(nums);

            System.out.println("Maximum Subarray Sum: " + res.maxSum);
            System.out.println("Start Index: " + res.startIndex);
            System.out.println("End Index: " + res.endIndex);
            System.out.println("Subarray: " + Arrays.toString(res.subarray));

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter integers only.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            sc.close();
        }

    }
}