package com.practice.coding.L1.intarray.level4;

import java.util.Arrays;
import java.util.OptionalInt;

public class MaxProductPairPr46 {
    public static OptionalInt findMaxProduct(int[] arr) {
        if (arr == null || arr.length < 2) {
            return OptionalInt.empty(); // Not enough elements
        }

        // Sort the array
        int[] sorted = Arrays.stream(arr).sorted().toArray();

        int n = sorted.length;

        // Two possible max products:
        // 1. Product of two largest numbers
        int product1 = sorted[n - 1] * sorted[n - 2];

        // 2. Product of two smallest numbers (both negative can make a large positive)
        int product2 = sorted[0] * sorted[1];

        return OptionalInt.of(Math.max(product1, product2));
    }

    public static void main(String[] args) {
        int[] arr = {-10, -3, 5, 6, -2, 8};

        OptionalInt maxProduct = findMaxProduct(arr);

        if (maxProduct.isPresent()) {
            System.out.println("Maximum product of two integers: " + maxProduct.getAsInt());
        } else {
            System.out.println("Array must contain at least two integers.");

        }
    }}