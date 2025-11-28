package com.practice.coding.L1.intarray.level3;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.OptionalInt;
import java.util.Scanner;

public class SmallestTwoElement_Pr31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input array size
            System.out.print("Enter number of elements: ");
            int n = sc.nextInt();

            if (n < 2) {
                System.out.println("Array must have at least two elements.");
                return;
            }

            int[] arr = new int[n];

            // Input array elements
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Find smallest and second smallest distinct elements
            OptionalInt smallest = Arrays.stream(arr).distinct().min();
            OptionalInt secondSmallest = Arrays.stream(arr)
                    .distinct()
                    .sorted()
                    .skip(1)
                    .findFirst();

            if (smallest.isPresent() && secondSmallest.isPresent()) {
                System.out.println("Smallest element: " + smallest.getAsInt());
                System.out.println("Second smallest element: " + secondSmallest.getAsInt());
            } else {
                System.out.println("No second smallest element found (all elements may be equal).");
            }

        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }

    }
}
