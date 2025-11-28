package com.practice.coding.L1.intarray.level4;

import java.util.Arrays;
import java.util.Scanner;

public class RotateArrayClockWise_Pr36 {
    public static void rotateClockwiseByOne(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return; // No rotation needed
        }

        int last = arr[arr.length - 1]; // Save last element
        // Shift elements to the right
        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = last; // Place last element at the front
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter array size: ");
            int n = sc.nextInt();
            if (n < 0) {
                System.out.println("Array size cannot be negative.");
                return;
            }

            int[] arr = new int[n];
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            System.out.println("Original array: " + Arrays.toString(arr));
            rotateClockwiseByOne(arr);
            System.out.println("Rotated array:  " + Arrays.toString(arr));

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }
}