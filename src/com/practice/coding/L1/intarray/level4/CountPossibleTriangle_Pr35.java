package com.practice.coding.L1.intarray.level4;

import java.util.Arrays;
import java.util.Scanner;

public class CountPossibleTriangle_Pr35 {
    public static int countTriangles(int[] arr) {
        if (arr == null || arr.length < 3) {
            return 0; // Not enough sides to form a triangle
        }

        // Sort the array to simplify the triangle inequality check
        Arrays.sort(arr);
        int n = arr.length;
        int count = 0;

        // Fix the largest side one by one (from end to start)
        for (int i = n - 1; i >= 2; i--) {
            int left = 0;
            int right = i - 1;

            // Use two-pointer technique
            while (left < right) {
                if (arr[left] + arr[right] > arr[i]) {
                    // All elements between left and right can form a triangle with arr[i]
                    count += (right - left);
                    right--;
                } else {
                    left++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number of elements: ");
            int n = sc.nextInt();

            if (n < 3) {
                System.out.println("At least 3 numbers are required to form a triangle.");
                return;
            }

            int[] arr = new int[n];
            System.out.println("Enter " + n + " positive integers:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                if (arr[i] <= 0) {
                    System.out.println("Side lengths must be positive integers.");
                    return;
                }
            }

            int result = countTriangles(arr);
            System.out.println("Number of possible triangles: " + result);

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }

    }
}