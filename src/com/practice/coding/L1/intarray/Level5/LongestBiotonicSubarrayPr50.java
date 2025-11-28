package com.practice.coding.L1.intarray.Level5;

import java.util.Arrays;
import java.util.Scanner;

public class LongestBiotonicSubarrayPr50 {
    public static int longestBitonicSubarray(int[] arr) {
        int n = arr.length;
        if (n == 0) return 0;
        if (n == 1) return 1;

        int[] inc = new int[n]; // Length of increasing subarray ending at i
        int[] dec = new int[n]; // Length of decreasing subarray starting at i

        // Initialize
        Arrays.fill(inc, 1);
        Arrays.fill(dec, 1);

        // Fill inc[] from left to right
        for (int i = 1; i < n; i++) {
            if (arr[i] > arr[i - 1]) {
                inc[i] = inc[i - 1] + 1;
            }
        }

        // Fill dec[] from right to left
        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] > arr[i + 1]) {
                dec[i] = dec[i + 1] + 1;
            }
        }

        // Find the maximum length of bitonic subarray
        int maxLen = 1;
        for (int i = 0; i < n; i++) {
            if (inc[i] > 1 && dec[i] > 1) { // Must have both increasing and decreasing parts
                maxLen = Math.max(maxLen, inc[i] + dec[i] - 1);
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter array size: ");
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

            int result = longestBitonicSubarray(arr);
            System.out.println("Length of Longest Bitonic Subarray: " + result);

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }
    }
