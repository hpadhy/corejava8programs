package com.practice.coding.L1.intarray.level2;

import java.util.ArrayList;

public class MoveAllZeroAtBgin_Pr21 {
    public static void moveZerosToStart(int[] arr) {
        ArrayList<Integer> temp = new ArrayList<>();
        int zeroCount = 0;

// Count zeros and collect non-zero elements
        for (int num : arr) {
            if (num == 0) {
                zeroCount++;
            } else {
                temp.add(num);
            }
        }

// Fill zeros at the start
        for (int i = 0; i < zeroCount; i++) {
            arr[i] = 0;
        }

// Fill non-zero elements
        for (int i = zeroCount; i < arr.length; i++) {
            arr[i] = temp.get(i - zeroCount);
        }
    }
    public static void main(String[] args) {
        int[] arr = {1, 0, 2, 0, 3, 0};
        moveZerosToStart(arr);

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
