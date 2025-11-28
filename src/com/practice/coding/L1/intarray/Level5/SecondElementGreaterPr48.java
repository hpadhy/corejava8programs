package com.practice.coding.L1.intarray.Level5;

import java.util.Arrays;
import java.util.Scanner;

public class SecondElementGreaterPr48 {public static void rearrange(int[] arr) {
    int n = arr.length;

    // Sort the array first
    Arrays.sort(arr);

    // Swap every adjacent pair starting from index 1
    for (int i = 1; i < n; i += 2) {
        // Swap arr[i] and arr[i-1]
        int temp = arr[i];
        arr[i] = arr[i - 1];
        arr[i - 1] = temp;
    }
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter array elements (space-separated): ");
            String[] input = sc.nextLine().trim().split("\\s+");

            // Convert to int array with validation
            int[] arr = Arrays.stream(input)
                    .mapToInt(Integer::parseInt)
                    .toArray();

            if (arr.length < 3) {
                System.out.println("Array must have at least 3 elements.");
                return;
            }

            rearrange(arr);

            System.out.println("Rearranged array: " + Arrays.toString(arr));

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }}