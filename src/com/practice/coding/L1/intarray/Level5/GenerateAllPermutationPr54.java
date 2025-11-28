package com.practice.coding.L1.intarray.Level5;

import java.util.Arrays;

public class GenerateAllPermutationPr54 {
    public static void permute(int[] arr, int idx) {
        if (idx == arr.length) {
            System.out.println(Arrays.toString(arr));
            return;
        }
        for (int i = idx; i < arr.length; i++) {
            swap(arr, idx, i);
            permute(arr, idx + 1);
            swap(arr, idx, i); // backtrack
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        permute(arr, 0);
    }
}
