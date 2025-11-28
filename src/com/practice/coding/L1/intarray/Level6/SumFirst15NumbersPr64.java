package com.practice.coding.L1.intarray.Level6;

public class SumFirst15NumbersPr64 {
    public static void main(String[] args) {
        int sum = 0;
        for (int i = 1; i <= 15; i++) {
            sum += i;
        }
        System.out.println("Sum of first 15 natural numbers: " + sum);
    }
}
