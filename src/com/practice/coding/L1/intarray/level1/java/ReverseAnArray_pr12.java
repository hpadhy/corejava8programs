package com.practice.coding.L1.intarray.level1.java;

import java.util.Arrays;
import java.util.Collections;

public class ReverseAnArray_pr12 {
    public static void main(String[] args) {
        Integer[] arr = {1, 2, 3, 4, 5};
        Collections.reverse(Arrays.asList(arr));
        System.out.println(Arrays.toString(arr));
    }
}
