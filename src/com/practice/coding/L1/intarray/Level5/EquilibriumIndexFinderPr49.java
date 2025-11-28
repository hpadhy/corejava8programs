package com.practice.coding.L1.intarray.Level5;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;

public class EquilibriumIndexFinderPr49 {
    public static List<Integer> findEquilibriumIndices(int[] arr) {
        List<Integer> result = new ArrayList<>();
        if (arr == null || arr.length < 3) {
            return result; // No equilibrium possible if less than 3 elements
        }

        long totalSum = IntStream.of(arr).asLongStream().sum();
        long leftSum = 0;

        for (int i = 0; i < arr.length; i++) {
            long rightSum = totalSum - leftSum - arr[i];
            if (leftSum == rightSum) {
                result.add(i);
            }
            leftSum += arr[i];
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter array size (>=3): ");
            int n = sc.nextInt();
            if (n < 3) {
                System.out.println("Array size must be at least 3.");
                return;
            }

            int[] arr = new int[n];
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            List<Integer> equilibriumIndices = findEquilibriumIndices(arr);

            if (equilibriumIndices.isEmpty()) {
                System.out.println("No equilibrium index found.");
            } else {
                System.out.println("Equilibrium indices: " + equilibriumIndices);
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }

    }
}