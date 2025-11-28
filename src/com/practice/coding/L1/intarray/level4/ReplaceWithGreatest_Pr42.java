package com.practice.coding.L1.intarray.level4;

public class ReplaceWithGreatest_Pr42 {
    public static void replaceWithGreatest(int[] arr) {
        int n = arr.length;
        int maxFromRight = -1; // Initialize with -1 for the last element

// Traverse from right to left
        for (int i = n - 1; i >= 0; i--) {
            int temp = arr[i]; // Store current element
            arr[i] = maxFromRight; // Replace with maxFromRight
            if (temp > maxFromRight) {
                maxFromRight = temp; // Update maxFromRight if needed
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};
        System.out.println("Original Array:");
        for (int num : arr) System.out.print(num + " ");

        replaceWithGreatest(arr);

        System.out.println("\nModified Array:");
        for (int num : arr) System.out.print(num + " ");
    }
}