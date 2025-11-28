package com.practice.coding.L1.intarray.level1.java;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class SecondHighest_Pr3 {
    public static void main(String[] args) {
        int[] numbers = {5, 9, 11, 2, 8, 21, 1};

        Optional<Integer> secondHighest = Arrays.stream(numbers)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
System.out.println("secondHighest::="+secondHighest);


        }
}
