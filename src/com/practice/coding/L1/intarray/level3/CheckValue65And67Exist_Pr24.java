package com.practice.coding.L1.intarray.level3;

import java.util.Arrays;

public class CheckValue65And67Exist_Pr24 {
    public static void main(String[] args) {
        int[] numbers = {10, 65, 20, 67, 90};

        // Check if 65 exists
        boolean has65 = Arrays.stream(numbers).anyMatch(n -> n == 65);

        // Check if 67 exists
        boolean has67 = Arrays.stream(numbers).anyMatch(n -> n == 67);

        if (has65 && has67) {
            System.out.println("Array contains both 65 and 67.");
        } else {
            System.out.println("Array does not contain both 65 and 67.");
        }
    }
}
