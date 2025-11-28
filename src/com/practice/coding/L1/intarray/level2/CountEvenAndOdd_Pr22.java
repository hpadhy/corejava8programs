package com.practice.coding.L1.intarray.level2;

public class CountEvenAndOdd_Pr22 {
    public static void main(String[] args) {
        int[] arr = {1, 20, 60, 31, 75, 40, 80};
        int countEven = 0, countOdd = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                countEven++;
            } else {
                countOdd++;
            }
        }

        System.out.println("Even Elements count: " + countEven);
        System.out.println("Odd Elements count: " + countOdd);
    }
}
