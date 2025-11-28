package com.practice.coding.L1.intarray.level3;

import java.util.Arrays;

public class RemoveDupRetNewLen_Pr25 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 4, 4, 5};

        // Remove duplicates using Java 8 Streams
        int[] uniqueArr = Arrays.stream(arr)
                .distinct() // Keep only unique elements
                .toArray();

        // Output the results
        System.out.println("Array without duplicates: " + Arrays.toString(uniqueArr));
        System.out.println("New length: " + uniqueArr.length);

    }
}
