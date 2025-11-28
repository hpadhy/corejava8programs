package com.practice.coding.L1.intarray.level1.java;

import java.util.Arrays;

public class Max_Mean_Avg_Pr7 {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};

        int max = Arrays.stream(numbers).max().getAsInt();
        double mean = Arrays.stream(numbers).average().getAsDouble();
        double avg = Arrays.stream(numbers).average().getAsDouble();

        System.out.println("Max: " + max);
        System.out.println("Mean: " + mean);
        System.out.println("Average: " + avg);
    }
}
