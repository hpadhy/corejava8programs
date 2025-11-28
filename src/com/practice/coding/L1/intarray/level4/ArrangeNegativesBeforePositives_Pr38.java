package com.practice.coding.L1.intarray.level4;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ArrangeNegativesBeforePositives_Pr38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Read array size
            System.out.print("Enter number of elements: ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                return;
            }
            int n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Array size must be positive.");
                return;
            }

            int[] arr = new int[n];
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input. Please enter integers only.");
                    return;
                }
                arr[i] = sc.nextInt();
            }

            // Rearrange using Java 8 Streams
            List<Integer> rearranged = IntStream.of(arr)
                    .boxed()
                    .sorted((a, b) -> {
                        if (a < 0 && b >= 0) return -1; // negatives first
                        if (a >= 0 && b < 0) return 1;  // positives later
                        return 0; // maintain relative order for same sign
                    })
                    .collect(Collectors.toList());

            // Output result
            System.out.println("Rearranged array (negatives first): " + rearranged);

        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            sc.close();
        }
    }





}
