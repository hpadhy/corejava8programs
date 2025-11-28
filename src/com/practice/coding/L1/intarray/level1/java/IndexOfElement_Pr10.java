package com.practice.coding.L1.intarray.level1.java;

import java.util.OptionalInt;
import java.util.Scanner;
import java.util.stream.IntStream;

public class IndexOfElement_Pr10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Read array size
            System.out.print("Enter the number of elements in the array: ");
            int n = scanner.nextInt();
            if (n <= 0) {
                System.out.println("Array size must be positive.");
                return;
            }

            int[] arr = new int[n];

            // Read array elements
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextInt();
            }

            // Read target element
            System.out.print("Enter the element to find: ");
            int target = scanner.nextInt();

            // Find index using Java 8 Streams
            OptionalInt indexOpt = IntStream.range(0, arr.length)
                    .filter(i -> arr[i] == target)
                    .findFirst();

            // Display result
            if (indexOpt.isPresent()) {
                System.out.println("Element " + target + " found at index: " + indexOpt.getAsInt());
            } else {
                System.out.println("Element " + target + " not found in the array.");
            }

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
        }
    }
}