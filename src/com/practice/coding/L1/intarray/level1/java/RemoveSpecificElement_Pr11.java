package com.practice.coding.L1.intarray.level1.java;

import java.util.Arrays;

public class RemoveSpecificElement_Pr11 {
    public static int[] remove(int[] arr, int index) {
        if (arr == null || index < 0 || index >= arr.length) {
            return arr;
        }
        int[] newArr = new int[arr.length - 1];
        for (int i = 0, k = 0; i < arr.length; i++) {
            if (i == index) continue;
            newArr[k++] = arr[i];
        }
        return newArr;
    }
    public static void main(String[] args) {
        int[] array = {25, 14, 56, 15, 36};
        System.out.println("Original: " + Arrays.toString(array));
        array = remove(array, 2);
        System.out.println("After Removal: " + Arrays.toString(array));
    }
}
