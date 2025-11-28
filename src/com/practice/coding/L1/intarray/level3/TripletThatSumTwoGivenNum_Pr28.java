package com.practice.coding.L1.intarray.level3;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class TripletThatSumTwoGivenNum_Pr28 {
    // Method to find and print triplets
    public static void findTriplets(int[] arr, int targetSum) {
        if (arr == null || arr.length < 3) {
            System.out.println("Array must contain at least 3 elements.");
            return;
        }

        Arrays.sort(arr); // Sort array for two-pointer approach
        boolean found = false;

        for (int i = 0; i < arr.length - 2; i++) {
            // Skip duplicate elements for the first number
            if (i > 0 && arr[i] == arr[i - 1]) continue;

            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];

                if (sum == targetSum) {
                    System.out.println("Triplet: " + arr[i] + ", " + arr[left] + ", " + arr[right]);
                    found = true;

                    // Skip duplicates for left and right
                    while (left < right && arr[left] == arr[left + 1]) left++;
                    while (left < right && arr[right] == arr[right - 1]) right--;

                    left++;
                    right--;
                } else if (sum < targetSum) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        if (!found) {
            System.out.println("No triplets found with sum = " + targetSum);
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input array size
            System.out.print("Enter number of elements: ");
            int n = sc.nextInt();
            if (n < 3) {
                System.out.println("Array must have at least 3 elements.");
                return;
            }

            int[] arr = new int[n];
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Input target sum
            System.out.print("Enter target sum: ");
            int targetSum = sc.nextInt();

            // Find triplets
            findTriplets(arr, targetSum);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }
}
