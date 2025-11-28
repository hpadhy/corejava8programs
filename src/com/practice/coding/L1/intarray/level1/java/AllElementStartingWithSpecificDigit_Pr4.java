package com.practice.coding.L1.intarray.level1.java;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AllElementStartingWithSpecificDigit_Pr4
    {
        public static void main(String[] args) {
            int[] numbers = {10, 15, 25, 30, 45, 50};

            List<Integer> startingWith2 = Arrays.stream(numbers)
                    .boxed()
                    .filter(n -> String.valueOf(n).startsWith("2"))
                    .collect(Collectors.toList());

            System.out.println("Numbers starting with 2: " + startingWith2);
        }
}
