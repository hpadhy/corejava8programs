package com.practice.coding.L1.intarray.level2;

import java.util.Arrays;

public class MoveAllOnesAtEnd_pr20 {
    public static void moveOnesToEnd(int[] arr) {
        int n = arr.length;
        int index = 0; // Pointer for placing non-1 elements

// Traverse the array and place non-1 elements at the correct position
        for (int i = 0; i < n; i++) {
            if (arr[i] != 1) {
                arr[index++] = arr[i];
            }
        }

// Fill the remaining positions with 1's
        while (index < n) {
            arr[index++] = 1;
        }
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 4, 1, 5};
        moveOnesToEnd(arr);
        System.out.println("Modified Array: " + Arrays.toString(arr));
    }
}
