package com.practice.coding.L1.intarray.level4;

import java.util.Arrays;
import java.util.Scanner;

public class Separate0sLeftAnd1sRight_Pr41 {
    // Function to segregate 0s and 1s in-place
    public static void segregateZerosOnes(int[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Array is empty or null.");
            return;
        }

        int left = 0;               // Pointer from start
        int right = arr.length - 1; // Pointer from end

        while (left < right) {
            // Move left pointer until we find a 1
            while (arr[left] == 0 && left < right) {
                left++;
            }
            // Move right pointer until we find a 0
            while (arr[right] == 1 && left < right) {
                right--;
            }
            // Swap misplaced 1 on left with 0 on right
            if (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter array elements (only 0s and 1s) separated by space: ");
            String[] input = sc.nextLine().trim().split("\\s+");

            // Validate and parse input
            int[] arr = Arrays.stream(input)
                    .mapToInt(s -> {
                        int val = Integer.parseInt(s);
                        if (val != 0 && val != 1) {
                            throw new IllegalArgumentException("Array must contain only 0s and 1s.");
                        }
                        return val;
                    })
                    .toArray();

            segregateZerosOnes(arr);

            System.out.println("Segregated array: " + Arrays.toString(arr));

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter integers only.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            sc.close();
        }
}}
