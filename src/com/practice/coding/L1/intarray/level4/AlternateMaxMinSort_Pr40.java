package com.practice.coding.L1.intarray.level4;

import java.util.Arrays;
import java.util.Scanner;

public class AlternateMaxMinSort_Pr40 {
    // Method to sort array in alternate max-min order
    public static int[] alternateSort(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0]; // Return empty array for invalid input
        }

        // Step 1: Sort the array in ascending order
        Arrays.sort(arr);

        int n = arr.length;
        int[] result = new int[n];

        // Step 2: Use two pointers for smallest and largest
        int left = 0, right = n - 1;
        int index = 0;

        // Step 3: Fill result alternately with max and min
        while (left <= right) {
            if (index < n) result[index++] = arr[right--]; // Max
            if (index < n) result[index++] = arr[left++];  // Min
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter array elements (space-separated): ");
            String[] input = sc.nextLine().trim().split("\\s+");

            // Convert input to int array
            int[] arr = Arrays.stream(input)
                    .mapToInt(Integer::parseInt)
                    .toArray();

            int[] sorted = alternateSort(arr);

            System.out.println("Alternate Max-Min Sorted Array: " + Arrays.toString(sorted));

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();

        }
    }}