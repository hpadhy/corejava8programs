package com.practice.coding.L1.intarray.Level5;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SmallestSubarraySumPr56 {
    public static int minSubArrayLen(int target, int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0; // No subarray possible
        }

        int n = nums.length;
        int minLen = Integer.MAX_VALUE;
        int left = 0;
        int sum = 0;

        for (int right = 0; right < n; right++) {
            sum += nums[right];

            // Shrink the window from the left while sum >= target
            while (sum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= nums[left++];
            }
        }

        return (minLen == Integer.MAX_VALUE) ? 0 : minLen;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input target value
            System.out.print("Enter target sum: ");
            int target = sc.nextInt();

            // Input array size
            System.out.print("Enter number of elements: ");
            int n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Array size must be positive.");
                return;
            }

            int[] nums = new int[n];
            System.out.println("Enter " + n + " positive integers:");
            for (int i = 0; i < n; i++) {
                nums[i] = sc.nextInt();
                if (nums[i] <= 0) {
                    System.out.println("Only positive integers are allowed.");
                    return;
                }
            }

            int result = minSubArrayLen(target, nums);
            if (result == 0) {
                System.out.println("No subarray found with sum >= " + target);
            } else {
                System.out.println("Smallest subarray length: " + result);
            }

        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }
}