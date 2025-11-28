package com.practice.coding.L1.intarray.level1.java;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayContainsSpecificValues_Pr9 {
    // Method to check if array contains a specific value using Java 8 Streams
    public static boolean containsValue(int[] array, int value) {
        if (array == null) {
            return false; // Null array can't contain any value
        }
        return Arrays.stream(array).anyMatch(x -> x == value);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Input array size
            System.out.print("Enter number of elements in the array: ");
            int size = scanner.nextInt();
            if (size < 0) {
                System.out.println("Array size cannot be negative.");
                return;
            }

            int[] array = new int[size];

            // Input array elements
            System.out.println("Enter " + size + " integers:");
            for (int i = 0; i < size; i++) {
                array[i] = scanner.nextInt();
            }

            // Input value to search
            System.out.print("Enter value to search: ");
            int value = scanner.nextInt();

            // Check and display result
            if (containsValue(array, value)) {
                System.out.println("Value " + value + " is present in the array.");
            } else {
                System.out.println("Value " + value + " is NOT present in the array.");
            }

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            scanner.close();

        }
}}
