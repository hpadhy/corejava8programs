package com.practice.coding.L1.intarray.level2;

public class FindMissingNum_pr16 {
    public static int findMissingNumber(int[] arr, int n) {
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }
        return expectedSum - actualSum;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6};
        int n = 6; // Range is [1, n]
        System.out.println("Missing Number: " + findMissingNumber(arr, n));
    }
}
