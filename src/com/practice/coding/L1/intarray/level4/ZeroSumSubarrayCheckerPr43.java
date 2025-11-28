package com.practice.coding.L1.intarray.level4;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ZeroSumSubarrayCheckerPr43 {
    public static boolean hasZeroSumSubarray(int[] arr) {
        Set<Integer> prefixSums = new HashSet<>();
        int sum = 0;

        for (int num : arr) {
            sum += num;

            // If sum is zero, or we've seen this sum before, subarray with sum zero exists
            if (sum == 0 || prefixSums.contains(sum)) {
                return true;
            }

            prefixSums.add(sum);
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number of elements: ");
            int n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Array size must be positive.");
                return;
            }

            int[] arr = new int[n];
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            boolean result = hasZeroSumSubarray(arr);
            if (result) {
                System.out.println("Array contains a subarray with sum zero.");
            } else {
                System.out.println("No subarray with sum zero found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }}