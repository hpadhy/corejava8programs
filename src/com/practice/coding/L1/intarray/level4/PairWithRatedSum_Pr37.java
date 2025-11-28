package com.practice.coding.L1.intarray.level4;

import java.util.Scanner;

public class PairWithRatedSum_Pr37 {
    public static boolean hasPairWithSum(int[] arr, int target) {
        int n = arr.length;

        if (n < 2) {
            return false; // No pair possible
        }

        // Find the pivot (index of largest element)
        int pivot = -1;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                pivot = i;
                break;
            }
        }

        // If no pivot found, array is not rotated
        if (pivot == -1) {
            pivot = n - 1;
        }

        // Left pointer is the smallest element
        int left = (pivot + 1) % n;
        // Right pointer is the largest element
        int right = pivot;

        // Search for the pair
        while (left != right) {
            int sum = arr[left] + arr[right];

            if (sum == target) {
                System.out.println("Pair found: (" + arr[left] + ", " + arr[right] + ")");
                return true;
            }

            // Move pointers in a circular manner
            if (sum < target) {
                left = (left + 1) % n;
            } else {
                right = (n + right - 1) % n;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input array size
            System.out.print("Enter number of elements: ");
            int n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Array size must be positive.");
                return;
            }

            int[] arr = new int[n];
            System.out.println("Enter " + n + " integers (sorted then rotated):");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Input target sum
            System.out.print("Enter target sum: ");
            int target = sc.nextInt();

            // Check for pair
            if (!hasPairWithSum(arr, target)) {
                System.out.println("No pair found with the given sum.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }
}