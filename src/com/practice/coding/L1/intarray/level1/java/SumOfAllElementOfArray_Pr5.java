package com.practice.coding.L1.intarray.level1.java;

import java.util.Arrays;

public class SumOfAllElementOfArray_Pr5 {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};

        int sum = Arrays.stream(numbers).sum();

        System.out.println("Sum: " + sum);
    }
}
